package org.datasource.jdbc.views.steam;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class SteamMediaViewBuilder {
    @Autowired
    private JDBCDataSourceConnector connector;

    public List<SteamMediaView> build() {
        List<SteamMediaView> views = new ArrayList<>();
        String sql = "SELECT * FROM steam_media_data LIMIT 1000";

        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                SteamMediaView view = new SteamMediaView();
                view.setSteamAppid(rs.getInt("steam_appid"));
                view.setHeaderImage(rs.getString("header_image"));
                view.setScreenshots(rs.getString("screenshots"));
                view.setBackground(rs.getString("background"));
                view.setMovies(rs.getString("movies"));
                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return views;
    }
}