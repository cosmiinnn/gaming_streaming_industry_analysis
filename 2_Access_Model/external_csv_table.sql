CREATE OR REPLACE DIRECTORY PROIECT_DIR AS 'C:\Proiect_Integrare';

GRANT READ, WRITE ON DIRECTORY PROIECT_DIR TO PUBLIC;

CREATE TABLE twitch_data_ext (
    rank_pos NUMBER,
    game_name VARCHAR2(255),
    stream_month NUMBER,
    stream_year NUMBER,
    hours_watched NUMBER,
    hours_streamed NUMBER,
    peak_viewers NUMBER,
    peak_channels NUMBER,
    streamers NUMBER,
    avg_viewers NUMBER,
    avg_channels NUMBER,
    avg_viewer_ratio NUMBER
)
ORGANIZATION EXTERNAL (
    TYPE ORACLE_LOADER
    DEFAULT DIRECTORY PROIECT_DIR
    ACCESS PARAMETERS (
        RECORDS DELIMITED BY NEWLINE
        SKIP 1 
        FIELDS TERMINATED BY ',' OPTIONALLY ENCLOSED BY '"'
        MISSING FIELD VALUES ARE NULL
    )
    LOCATION ('Twitch_game_data.csv')
)
REJECT LIMIT UNLIMITED;