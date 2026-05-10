package org.datasource;

import org.datasource.mongodb.views.reviews.SteamReviewView;
import org.datasource.mongodb.views.reviews.SteamReviewViewBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/steam-reviews")
public class RESTViewServiceMongoDB {

	@Autowired
	private SteamReviewViewBuilder steamReviewViewBuilder;

	@GetMapping(value = "/data", produces = "application/json")
	public List<SteamReviewView> getReviews() {
		return steamReviewViewBuilder.build();
	}
}