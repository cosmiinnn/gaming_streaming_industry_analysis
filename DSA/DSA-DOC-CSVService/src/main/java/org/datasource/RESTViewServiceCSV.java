package org.datasource;

import org.datasource.csv.views.twitch.TwitchGameView;
import org.datasource.csv.views.twitch.TwitchGameViewBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/twitch-data")
public class RESTViewServiceCSV {

	@Autowired
	private TwitchGameViewBuilder twitchGameViewBuilder;

	@GetMapping(value = "/all", produces = "application/json")
	public List<TwitchGameView> getTwitchData() {
		return twitchGameViewBuilder.build();
	}
}