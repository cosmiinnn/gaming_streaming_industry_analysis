package org.datasource.jdbc.views.steam;

import lombok.Data;

@Data
public class SteamMediaView {
    private Integer steamAppid;
    private String headerImage;
    private String screenshots;
    private String background;
    private String movies;
}