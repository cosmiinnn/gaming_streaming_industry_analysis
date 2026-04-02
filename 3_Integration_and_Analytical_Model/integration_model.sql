CREATE OR REPLACE VIEW V_CONSOLIDARE_INTEGRALA AS
WITH Twitch_Unic AS (
    SELECT 
        TRIM(LOWER(game_name)) AS game_name_clean,
        MAX(peak_viewers) AS max_peak,
        ROUND(AVG(avg_viewers), 0) AS avg_mean
    FROM twitch_data_ext
    GROUP BY TRIM(LOWER(game_name))
)
SELECT 
    s."appid",
    s."name" AS nume_joc,
    s."genres" AS gen_joc,
    s."developer" AS dezvoltator,
    CAST(s."price" AS NUMBER) AS pret_usd,
    NVL(t.max_peak, 0) AS spectatori_maximi,
    NVL(t.avg_mean, 0) AS spectatori_medii
FROM "v_steam"@pg_v_link s
LEFT JOIN Twitch_Unic t ON TRIM(LOWER(s."name")) = t.game_name_clean;

-- TABELA DIMENSIONALA (Categoriile)
CREATE OR REPLACE VIEW V_DIM_JOCURI AS
SELECT DISTINCT "appid", nume_joc, gen_joc, dezvoltator
FROM V_CONSOLIDARE_INTEGRALA;

-- TABELA DE FAPTE (Cifrele)
CREATE OR REPLACE VIEW V_FACT_METRICS AS
SELECT "appid", pret_usd, spectatori_maximi, spectatori_medii
FROM V_CONSOLIDARE_INTEGRALA;