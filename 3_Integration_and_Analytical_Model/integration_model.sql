CREATE OR REPLACE VIEW V_CONSOLIDARE_INTEGRALA AS
SELECT 
    s."appid",
    s."name" AS nume_joc,
    s."genres" AS gen_joc,
    s."developer" AS dezvoltator,
    CAST(s."price" AS NUMBER) AS pret_usd,
    NVL(t.peak_viewers, 0) AS spectatori_maximi,
    NVL(t.avg_viewers, 0) AS spectatori_medii
FROM "v_steam"@pg_v_link s
LEFT JOIN twitch_data_ext t ON TRIM(LOWER(s."name")) = TRIM(LOWER(t.game_name));

-- TABELA DIMENSIONALA (Categoriile)
CREATE OR REPLACE VIEW V_DIM_JOCURI AS
SELECT DISTINCT "appid", nume_joc, gen_joc, dezvoltator
FROM V_CONSOLIDARE_INTEGRALA;

-- TABELA DE FAPTE (Cifrele)
CREATE OR REPLACE VIEW V_FACT_METRICS AS
SELECT "appid", pret_usd, spectatori_maximi, spectatori_medii
FROM V_CONSOLIDARE_INTEGRALA;