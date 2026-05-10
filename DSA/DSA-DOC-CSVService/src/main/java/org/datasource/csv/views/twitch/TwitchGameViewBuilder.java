package org.datasource.csv.views.twitch;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

@Component
public class TwitchGameViewBuilder {

    @Value("${csv.data.source.file.path}")
    private String csvFilePath;

    public List<TwitchGameView> build() {
        List<TwitchGameView> views = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] values = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                if (values.length >= 12) {
                    TwitchGameView view = new TwitchGameView();

                    try {
                        // Eliminăm posibilele ghilimele de la început și sfârșit cu replace("\"", "")
                        view.setRank(Integer.parseInt(values[0].replace("\"", "").trim()));
                        view.setGame(values[1].replace("\"", "").trim());
                        view.setMonth(Integer.parseInt(values[2].replace("\"", "").trim()));
                        view.setYear(Integer.parseInt(values[3].replace("\"", "").trim()));
                        view.setHoursWatched(Long.parseLong(values[4].replace("\"", "").trim()));
                        view.setHoursStreamed(values[5].replace("\"", "").trim());
                        view.setPeakViewers(Integer.parseInt(values[6].replace("\"", "").trim()));
                        view.setPeakChannels(Integer.parseInt(values[7].replace("\"", "").trim()));
                        view.setStreamers(Integer.parseInt(values[8].replace("\"", "").trim()));
                        view.setAvgViewers(Integer.parseInt(values[9].replace("\"", "").trim()));
                        view.setAvgChannels(Integer.parseInt(values[10].replace("\"", "").trim()));
                        view.setAvgViewerRatio(Double.parseDouble(values[11].replace("\"", "").trim()));

                        views.add(view);
                    } catch (NumberFormatException e) {
                        System.err.println("Eroare la parsarea rândului: " + line);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return views;
    }
}