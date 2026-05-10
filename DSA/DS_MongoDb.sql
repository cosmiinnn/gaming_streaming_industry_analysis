CREATE OR REPLACE VIEW view_steam_reviews AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<id: STRING, appId: INT, appName: STRING, reviewText: STRING, reviewScore: INT, reviewVotes: INT>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService', 
            'getRESTDataDocument', 
            'http://localhost:8091/DSA-NoSQL-MongoDBService/rest/steam-reviews/data'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view LATERAL VIEW explode(json_view.array) AS v;