package org.datasource.jdbc.views.steam;

import lombok.Data;

@Data
public class SteamSupportView {
    private Integer steamAppid;
    private String website;
    private String supportUrl;
    private String supportEmail;
}