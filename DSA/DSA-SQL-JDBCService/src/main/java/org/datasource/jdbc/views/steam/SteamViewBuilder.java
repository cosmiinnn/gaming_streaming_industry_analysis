package org.datasource.jdbc.views.steam;

import org.datasource.jdbc.JDBCDataSourceConnector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class SteamViewBuilder {
    @Autowired
    private JDBCDataSourceConnector connector;

    public List<SteamView> build() {
        List<SteamView> views = new ArrayList<>();
        String sql = "SELECT * FROM steam LIMIT 1000";

        try (Connection conn = connector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                SteamView view = new SteamView();
                view.setAppid(rs.getInt("appid"));
                view.setName(rs.getString("name"));
                view.setReleaseDate(rs.getDate("release_date"));
                view.setEnglish(rs.getInt("english"));
                view.setDeveloper(rs.getString("developer"));
                view.setPublisher(rs.getString("publisher"));
                view.setPlatforms(rs.getString("platforms"));
                view.setRequiredAge(rs.getInt("required_age"));
                view.setCategories(rs.getString("categories"));
                view.setGenres(rs.getString("genres"));
                view.setSteamspyTags(rs.getString("steamspy_tags"));
                view.setAchievements(rs.getInt("achievements"));
                view.setPositiveRatings(rs.getInt("positive_ratings"));
                view.setNegativeRatings(rs.getInt("negative_ratings"));
                view.setAveragePlaytime(rs.getInt("average_playtime"));
                view.setMedianPlaytime(rs.getInt("median_playtime"));
                view.setOwners(rs.getString("owners"));
                view.setPrice(rs.getBigDecimal("price"));
                views.add(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return views;
    }
}