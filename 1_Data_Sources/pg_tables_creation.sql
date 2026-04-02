CREATE TABLE steam (
    appid INT PRIMARY KEY,
    name VARCHAR(255),
    release_date DATE,
    english INT,
    developer VARCHAR(255),
    publisher VARCHAR(255),
    platforms VARCHAR(255),
    required_age INT,
    categories TEXT,
    genres TEXT,
    steamspy_tags TEXT,
    achievements INT,
    positive_ratings INT,
    negative_ratings INT,
    average_playtime INT,
    median_playtime INT,
    owners VARCHAR(100),
    price DECIMAL(10, 2)
);

CREATE TABLE steam_description_data (
    steam_appid INT,
    detailed_description TEXT,
    about_the_game TEXT,
    short_description TEXT
);

CREATE TABLE steam_support_info (
    steam_appid INT,
    website TEXT,
    support_url TEXT,
    support_email VARCHAR(255)
);

CREATE TABLE steam_media_data (
    steam_appid INT,
    header_image TEXT,
    screenshots TEXT,
    background TEXT,
    movies TEXT
);

CREATE TABLE steam_requirements_data (
    steam_appid INT,
    pc_requirements TEXT,
    mac_requirements TEXT,
    linux_requirements TEXT,
    minimum TEXT,
    recommended TEXT
);
