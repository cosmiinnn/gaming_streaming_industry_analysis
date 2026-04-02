DO $$
DECLARE
    r RECORD;
    view_cols TEXT;
BEGIN
    FOR r IN SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' AND table_type = 'BASE TABLE'
    LOOP
        SELECT string_agg(
            CASE
                WHEN data_type IN ('integer', 'numeric', 'bigint', 'smallint', 'real', 'double precision') THEN 
                    '"' || column_name || '"'
                ELSE 
                    'CAST(SUBSTRING(CAST("' || column_name || '" AS TEXT) FROM 1 FOR 500) AS VARCHAR(500)) AS "' || column_name || '"'
            END, ', '
        ) INTO view_cols
        FROM information_schema.columns
        WHERE table_name = r.table_name;

        EXECUTE 'DROP VIEW IF EXISTS "v_' || r.table_name || '" CASCADE';

        EXECUTE 'CREATE VIEW "v_' || r.table_name || '" AS SELECT ' || view_cols || ' FROM "' || r.table_name || '"';
    END LOOP;
END $$;


SELECT * FROM "v_steam"@pg_v_link;