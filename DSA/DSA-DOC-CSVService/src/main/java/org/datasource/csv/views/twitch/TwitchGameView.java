package org.datasource.csv.views.twitch;

import lombok.Data;

@Data
public final class TwitchGameView {
    private Integer rank;
    private String game;
    private Integer month;
    private Integer year;
    private Long hoursWatched;
    private String hoursStreamed;
    private Integer peakViewers;
    private Integer peakChannels;
    private Integer streamers;
    private Integer avgViewers;
    private Integer avgChannels;
    private Double avgViewerRatio;
}