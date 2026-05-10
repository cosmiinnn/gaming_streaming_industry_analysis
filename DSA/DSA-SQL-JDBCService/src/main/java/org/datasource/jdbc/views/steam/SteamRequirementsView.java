package org.datasource.jdbc.views.steam;

import lombok.Data;

@Data
public class SteamRequirementsView {
    private Integer steamAppid;
    private String pcRequirements;
    private String macRequirements;
    private String linuxRequirements;
    private String minimum;
    private String recommended;
}