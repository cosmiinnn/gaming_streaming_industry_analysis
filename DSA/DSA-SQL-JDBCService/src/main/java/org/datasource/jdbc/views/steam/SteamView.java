package org.datasource.jdbc.views.steam;

import lombok.Data;
import java.util.Date;
import java.math.BigDecimal;

@Data
public class SteamView {
    private Integer appid;
    private String name;
    private Date releaseDate;
    private Integer english;
    private String developer;
    private String publisher;
    private String platforms;
    private Integer requiredAge;
    private String categories;
    private String genres;
    private String steamspyTags;
    private Integer achievements;
    private Integer positiveRatings;
    private Integer negativeRatings;
    private Integer averagePlaytime;
    private Integer medianPlaytime;
    private String owners;
    private BigDecimal price;
}