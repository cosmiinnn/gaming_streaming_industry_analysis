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

----------------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE VIEW view_steam_descriptions AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<steamAppid: INT, detailedDescription: STRING, aboutTheGame: STRING, shortDescription: STRING>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService', 
            'getRESTDataDocument', 
            'http://localhost:8090/DSA-SQL-JDBCService/rest/steam-data/descriptions'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view LATERAL VIEW explode(json_view.array) AS v;

----------------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE VIEW view_steam_support AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<steamAppid: INT, website: STRING, supportUrl: STRING, supportEmail: STRING>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService', 
            'getRESTDataDocument', 
            'http://localhost:8090/DSA-SQL-JDBCService/rest/steam-data/support'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view LATERAL VIEW explode(json_view.array) AS v;

----------------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE VIEW view_steam_media AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<steamAppid: INT, headerImage: STRING, screenshots: STRING, background: STRING, movies: STRING>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService', 
            'getRESTDataDocument', 
            'http://localhost:8090/DSA-SQL-JDBCService/rest/steam-data/media'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view LATERAL VIEW explode(json_view.array) AS v;

----------------------------------------------------------------------------------------------------------------------------

CREATE OR REPLACE VIEW view_steam_requirements AS
WITH json_view AS (
    SELECT from_json(
        json_raw.data,
        'ARRAY<STRUCT<steamAppid: INT, pcRequirements: STRING, macRequirements: STRING, linuxRequirements: STRING, minimum: STRING, recommended: STRING>>'
    ) AS array
    FROM (
        SELECT java_method(
            'org.spark.service.rest.QueryRESTDataService', 
            'getRESTDataDocument', 
            'http://localhost:8090/DSA-SQL-JDBCService/rest/steam-data/requirements'
        ) AS data
    ) json_raw
)
SELECT v.*
FROM json_view LATERAL VIEW explode(json_view.array) AS v;

























