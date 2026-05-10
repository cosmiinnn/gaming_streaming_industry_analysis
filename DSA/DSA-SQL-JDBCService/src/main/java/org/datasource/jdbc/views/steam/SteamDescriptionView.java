package org.datasource.jdbc.views.steam;

import lombok.Data;

@Data
public class SteamDescriptionView {
    private Integer steamAppid;
    private String detailedDescription;
    private String aboutTheGame;
    private String shortDescription;
}