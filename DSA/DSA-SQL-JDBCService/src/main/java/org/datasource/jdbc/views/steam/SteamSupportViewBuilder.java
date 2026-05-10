package org.datasource.jdbc.views.steam;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class SteamSupportViewBuilder {
    @Autowired
    private JDBCDataSourceConnector connector;

    public List<SteamSupportView> build() {
        List<SteamSupportView> views = new ArrayList<>();
        String sql = "SELECT * FROM steam_support_info LIMIT 1000";

        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                SteamSupportView view = new SteamSupportView();
                view.setSteamAppid(rs.getInt("steam_appid"));
                view.setWebsite(rs.getString("website"));
                view.setSupportUrl(rs.getString("support_url"));
                view.setSupportEmail(rs.getString("support_email"));
                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return views;
    }
}