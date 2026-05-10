CREATE OR REPLACE VIEW view_twitch_data AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<rank: INT, game: STRING, month: INT, year: INT, hoursWatched: BIGINT, hoursStreamed: STRING, peakViewers: INT, peakChannels: INT, streamers: INT, avgViewers: INT, avgChannels: INT, avgViewerRatio: DOUBLE>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService', 
            'getRESTDataDocument', 
            'http://localhost:8092/DSA-DOC-CSVService/rest/twitch-data/all'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view LATERAL VIEW explode(json_view.array) AS v;