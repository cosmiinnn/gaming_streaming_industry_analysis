package org.j4di;

import org.j4di.views.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/olap")
public class RESTViewService {

	@Autowired private CubePiataViewBuilder cubeBuilder;
	@Autowired private RollupIerarhieViewBuilder rollupBuilder;
	@Autowired private RankingGenuriViewBuilder rankingBuilder;
	@Autowired private NtileTiersViewBuilder ntileBuilder;
	@Autowired private LagCompetitieViewBuilder lagBuilder;
	@Autowired private CotaPiataViewBuilder cotaPiataBuilder;
	@Autowired private PivotPreturiViewBuilder pivotBuilder;
	@Autowired private AnalizaSentimentViewBuilder sentimentBuilder;
	@Autowired private PercentileAudientaViewBuilder percentileBuilder;
	@Autowired private AnalizaParetoViewBuilder paretoBuilder;

	@GetMapping(value = "/market-analysis", produces = "application/json")
	public List<CubePiataView> getMarketAnalysis() {
		return cubeBuilder.build();
	}

	@GetMapping(value = "/hierarchy", produces = "application/json")
	public List<RollupIerarhieView> getHierarchy() {
		return rollupBuilder.build();
	}

	@GetMapping(value = "/ranking", produces = "application/json")
	public List<RankingGenuriView> getRanking() {
		return rankingBuilder.build();
	}

	@GetMapping(value = "/tiers", produces = "application/json")
	public List<NtileTiersView> getTiers() {
		return ntileBuilder.build();
	}

	@GetMapping(value = "/competition", produces = "application/json")
	public List<LagCompetitieView> getCompetition() {
		return lagBuilder.build();
	}

	@GetMapping(value = "/market-share", produces = "application/json")
	public List<CotaPiataView> getMarketShare() {
		return cotaPiataBuilder.build();
	}

	@GetMapping(value = "/price-pivot", produces = "application/json")
	public List<PivotPreturiView> getPricePivot() {
		return pivotBuilder.build();
	}

	@GetMapping(value = "/sentiment", produces = "application/json")
	public List<AnalizaSentimentView> getSentiment() {
		return sentimentBuilder.build();
	}

	@GetMapping(value = "/percentiles", produces = "application/json")
	public List<PercentileAudientaView> getPercentiles() {
		return percentileBuilder.build();
	}

	@GetMapping(value = "/pareto", produces = "application/json")
	public List<AnalizaParetoView> getPareto() {
		return paretoBuilder.build();
	}
}