package org.datasource.jdbc.views.steam;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class SteamRequirementsViewBuilder {
    @Autowired
    private JDBCDataSourceConnector connector;

    public List<SteamRequirementsView> build() {
        List<SteamRequirementsView> views = new ArrayList<>();
        String sql = "SELECT * FROM steam_requirements_data LIMIT 1000";

        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                SteamRequirementsView view = new SteamRequirementsView();
                view.setSteamAppid(rs.getInt("steam_appid"));
                view.setPcRequirements(rs.getString("pc_requirements"));
                view.setMacRequirements(rs.getString("mac_requirements"));
                view.setLinuxRequirements(rs.getString("linux_requirements"));
                view.setMinimum(rs.getString("minimum"));
                view.setRecommended(rs.getString("recommended"));
                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return views;
    }
}