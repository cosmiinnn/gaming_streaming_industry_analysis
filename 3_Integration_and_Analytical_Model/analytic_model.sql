-- View_Analitic_OLAP_1: Analiza Pieței cu CUBE
CREATE OR REPLACE VIEW V_OLAP_CUBE_PIATA AS
SELECT 
    NVL(d.gen_joc, 'TOTAL GENURI') AS categorie_gen,
    NVL(d.dezvoltator, 'TOTAL DEZVOLTATORI') AS companie,
    COUNT(f."appid") AS nr_jocuri,
    ROUND(AVG(f.pret_usd), 2) AS pret_mediu,
    SUM(f.spectatori_maximi) AS audienta_maxima_totala
FROM V_DIM_JOCURI d
JOIN V_FACT_METRICS f ON d."appid" = f."appid"
GROUP BY CUBE(d.gen_joc, d.dezvoltator)
HAVING SUM(f.spectatori_maximi) > 0
ORDER BY 
    GROUPING(d.gen_joc),
    GROUPING(d.dezvoltator),
    audienta_maxima_totala DESC;
	
-- View_Analitic_OLAP_2: Ierarhia Companiei (ROLLUP)
CREATE OR REPLACE VIEW V_OLAP_ROLLUP_IERARHIE AS
SELECT 
    NVL(d.dezvoltator, 'TOTAL GLOBAL (INDUSTRIE)') AS dezvoltator,
    NVL(d.nume_joc, 'SUBTOTAL COMPANIE') AS joc,
    SUM(f.spectatori_medii) AS audienta_medie
FROM V_DIM_JOCURI d
JOIN V_FACT_METRICS f ON d."appid" = f."appid"
GROUP BY ROLLUP(d.dezvoltator, d.nume_joc)
HAVING SUM(f.spectatori_medii) > 0
ORDER BY 
    GROUPING(d.dezvoltator),
    d.dezvoltator, 
    GROUPING(d.nume_joc),
    audienta_medie DESC;

-- View_Analitic_OLAP_3: Clasament Fără Decalaje (DENSE_RANK)
CREATE OR REPLACE VIEW V_OLAP_RANKING_GENURI AS
SELECT 
    d.gen_joc,
    d.nume_joc,
    f.spectatori_maximi,
    DENSE_RANK() OVER (PARTITION BY d.gen_joc ORDER BY f.spectatori_maximi DESC) AS loc_in_clasament_gen
FROM V_DIM_JOCURI d
JOIN V_FACT_METRICS f ON d."appid" = f."appid"
WHERE f.spectatori_maximi > 0;

-- View_Analitic_OLAP_4: Segmentare în Tiers (NTILE)
CREATE OR REPLACE VIEW V_OLAP_NTILE_TIERS AS
SELECT 
    nume_joc,
    dezvoltator,
    spectatori_medii,
    NTILE(4) OVER (ORDER BY spectatori_medii DESC) AS tier_audienta
FROM V_FACT_METRICS
JOIN V_DIM_JOCURI USING ("appid")
WHERE spectatori_medii > 0;

-- View_Analitic_OLAP_5: Analiza Concurenței (LAG)
CREATE OR REPLACE VIEW V_OLAP_LAG_COMPETITIE AS
WITH Date_Curate AS (
    SELECT 
        d.gen_joc,
        d.nume_joc,
        MAX(f.spectatori_maximi) AS spectatori_maximi
    FROM V_DIM_JOCURI d
    JOIN V_FACT_METRICS f ON d."appid" = f."appid"
    WHERE f.spectatori_maximi > 0
    GROUP BY d.gen_joc, d.nume_joc
)
SELECT 
    gen_joc,
    nume_joc,
    spectatori_maximi,
    LAG(spectatori_maximi, 1, 0) OVER (PARTITION BY gen_joc ORDER BY spectatori_maximi DESC) AS spectatori_loc_anterior,
    (LAG(spectatori_maximi, 1, spectatori_maximi) OVER (PARTITION BY gen_joc ORDER BY spectatori_maximi DESC) - spectatori_maximi) AS deficit_recuperat
FROM Date_Curate;

-- View_Analitic_OLAP_6: Monopol și Cota de Piață (RATIO_TO_REPORT)
CREATE OR REPLACE VIEW V_OLAP_COTA_PIATA AS
WITH Date_Curate AS (
    SELECT 
        d.gen_joc,
        d.nume_joc,
        MAX(f.spectatori_maximi) AS spectatori_maximi
    FROM V_DIM_JOCURI d
    JOIN V_FACT_METRICS f ON d."appid" = f."appid"
    WHERE f.spectatori_maximi > 0
    GROUP BY d.gen_joc, d.nume_joc
)
SELECT 
    gen_joc,
    nume_joc,
    spectatori_maximi,
    SUM(spectatori_maximi) OVER (PARTITION BY gen_joc) AS total_spectatori_gen,
    ROUND((spectatori_maximi / SUM(spectatori_maximi) OVER (PARTITION BY gen_joc)) * 100, 2) AS cota_piata_procente
FROM Date_Curate
ORDER BY gen_joc, cota_piata_procente DESC;

-- View_Analitic_OLAP_7: Pivotarea Categoriilor de Preț (PIVOT MANUAL)
CREATE OR REPLACE VIEW V_OLAP_PIVOT_PRETURI AS
SELECT 
    d.gen_joc,
    COUNT(f."appid") AS total_jocuri,
    COUNT(CASE WHEN f.pret_usd = 0 THEN 1 END) AS jocuri_gratuite,
    COUNT(CASE WHEN f.pret_usd > 0 AND f.pret_usd <= 20 THEN 1 END) AS jocuri_buget,
    COUNT(CASE WHEN f.pret_usd > 20 THEN 1 END) AS jocuri_premium
FROM V_DIM_JOCURI d
JOIN V_FACT_METRICS f ON d."appid" = f."appid"
GROUP BY d.gen_joc
HAVING COUNT(f."appid") > 0
ORDER BY total_jocuri DESC;

-- View_Analitic_OLAP_8 - Text Mining pe NoSQL
CREATE OR REPLACE VIEW V_ANALIZA_SENTIMENT_MONGO AS
WITH Scoruri_Cuvinte AS (
    SELECT 
        jt.app_name AS nume_joc,
        COUNT(*) AS total_recenzii,
        
        COUNT(CASE WHEN LOWER(jt.review_text) LIKE '%good%' 
                     OR LOWER(jt.review_text) LIKE '%best%' 
                     OR LOWER(jt.review_text) LIKE '%amazing%' 
                     OR LOWER(jt.review_text) LIKE '%fun%' THEN 1 END) AS scor_pozitiv,
                     
        COUNT(CASE WHEN LOWER(jt.review_text) LIKE '%bad%' 
                     OR LOWER(jt.review_text) LIKE '%worst%' 
                     OR LOWER(jt.review_text) LIKE '%terrible%' 
                     OR LOWER(jt.review_text) LIKE '%boring%' THEN 1 END) AS scor_negativ
    FROM JSON_TABLE(
        GET_MONGO_REVIEWS(), '$[*]' 
        COLUMNS (
            app_name VARCHAR2(255) PATH '$.app_name',
            review_text VARCHAR2(4000) PATH '$.review_text'
        )
    ) jt
    GROUP BY jt.app_name
)
SELECT 
    nume_joc,
    total_recenzii,
    scor_pozitiv,
    scor_negativ,
    CASE 
        WHEN scor_pozitiv > scor_negativ THEN 'Sentiment Pozitiv'
        WHEN scor_negativ > scor_pozitiv THEN 'Sentiment Negativ'
        ELSE 'Sentiment Neutru/Mixt'
    END AS verdict_comunitate
FROM Scoruri_Cuvinte
ORDER BY total_recenzii DESC;

-- View_Analitic_OLAP_9: Clasificare în Percentile (PERCENT_RANK)
CREATE OR REPLACE VIEW V_OLAP_PERCENTILE_AUDIENTA AS
WITH Date_Curate AS (
    SELECT 
        d.gen_joc, 
        d.nume_joc, 
        MAX(f.spectatori_medii) AS spectatori_medii
    FROM V_DIM_JOCURI d
    JOIN V_FACT_METRICS f ON d."appid" = f."appid"
    WHERE f.spectatori_medii > 0
    GROUP BY d.gen_joc, d.nume_joc
)
SELECT 
    gen_joc,
    nume_joc,
    spectatori_medii,
    
    ROUND(PERCENT_RANK() OVER (PARTITION BY gen_joc ORDER BY spectatori_medii DESC) * 100, 2) AS top_procentual_gen,
    
    CASE 
        WHEN PERCENT_RANK() OVER (PARTITION BY gen_joc ORDER BY spectatori_medii DESC) <= 0.10 THEN 'Top 10%'
        WHEN PERCENT_RANK() OVER (PARTITION BY gen_joc ORDER BY spectatori_medii DESC) <= 0.25 THEN 'Top 25%'
        WHEN PERCENT_RANK() OVER (PARTITION BY gen_joc ORDER BY spectatori_medii DESC) <= 0.50 THEN 'Peste Medie'
        ELSE 'Sub Medie'
    END AS categorie_performanta
FROM Date_Curate
ORDER BY gen_joc, spectatori_medii DESC;

-- View_Analitic_OLAP_10: Analiza Pareto (Regula 80/20)
CREATE OR REPLACE VIEW V_OLAP_ANALIZA_PARETO AS
WITH Date_Curate AS (
    SELECT 
        d.gen_joc,
        d.nume_joc,
        MAX(f.spectatori_maximi) AS audienta
    FROM V_DIM_JOCURI d
    JOIN V_FACT_METRICS f ON d."appid" = f."appid"
    WHERE f.spectatori_maximi > 0
    GROUP BY d.gen_joc, d.nume_joc
),
Calcule_Pareto AS (
    SELECT 
        gen_joc,
        nume_joc,
        audienta,
        SUM(audienta) OVER (ORDER BY audienta DESC ROWS UNBOUNDED PRECEDING) AS audienta_cumulata,
        SUM(audienta) OVER () AS audienta_totala_absoluta
    FROM Date_Curate
)
SELECT 
    gen_joc,
    nume_joc,
    audienta,
    ROUND((audienta_cumulata / audienta_totala_absoluta) * 100, 2) AS procent_cumulat_din_piata,
    CASE 
        WHEN (audienta_cumulata / audienta_totala_absoluta) <= 0.80 THEN 'Generator Principal (Top 80% Audienta)'
        ELSE 'Nisa / Long Tail (Restul de 20%)'
    END AS clasificare_pareto
FROM Calcule_Pareto
ORDER BY audienta DESC;