package org.datasource;

import org.datasource.jdbc.views.steam.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
// Această cale se adaugă la ce ai în application.properties (context-path)
@RequestMapping("/steam-data")
public class RESTViewServiceJDBC {

	@Autowired
	private SteamViewBuilder steamViewBuilder;

	@Autowired
	private SteamDescriptionViewBuilder steamDescriptionViewBuilder;

	@Autowired
	private SteamSupportViewBuilder steamSupportViewBuilder;

	@Autowired
	private SteamMediaViewBuilder steamMediaViewBuilder;

	@Autowired
	private SteamRequirementsViewBuilder steamRequirementsViewBuilder;

	// 1. Endpoint pentru tabelul principal 'steam'
	@GetMapping(value = "/all", produces = "application/json")
	public List<SteamView> getSteamGames() {
		return steamViewBuilder.build();
	}

	// 2. Endpoint pentru descrieri
	@GetMapping(value = "/descriptions", produces = "application/json")
	public List<SteamDescriptionView> getSteamDescriptions() {
		return steamDescriptionViewBuilder.build();
	}

	// 3. Endpoint pentru suport
	@GetMapping(value = "/support", produces = "application/json")
	public List<SteamSupportView> getSteamSupport() {
		return steamSupportViewBuilder.build();
	}

	// 4. Endpoint pentru media (imagini/video)
	@GetMapping(value = "/media", produces = "application/json")
	public List<SteamMediaView> getSteamMedia() {
		return steamMediaViewBuilder.build();
	}

	// 5. Endpoint pentru cerințe de sistem
	@GetMapping(value = "/requirements", produces = "application/json")
	public List<SteamRequirementsView> getSteamRequirements() {
		return steamRequirementsViewBuilder.build();
	}
}