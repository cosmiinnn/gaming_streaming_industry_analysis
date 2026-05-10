package org.datasource.jdbc.views.steam;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class SteamDescriptionViewBuilder {
    @Autowired
    private JDBCDataSourceConnector connector;

    public List<SteamDescriptionView> build() {
        List<SteamDescriptionView> views = new ArrayList<>();
        String sql = "SELECT * FROM steam_description_data LIMIT 1000";

        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                SteamDescriptionView view = new SteamDescriptionView();
                view.setSteamAppid(rs.getInt("steam_appid"));
                view.setDetailedDescription(rs.getString("detailed_description"));
                view.setAboutTheGame(rs.getString("about_the_game"));
                view.setShortDescription(rs.getString("short_description"));
                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return views;
    }
}