package org.datasource.mongodb.views.reviews;

import lombok.Data;

@Data
public final class SteamReviewView {

    private String id;
    private Integer appId;
    private String appName;
    private String reviewText;
    private Integer reviewScore;
    private Integer reviewVotes;
}