package org.j4di.views;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CubePiataViewBuilder {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<CubePiataView> build() {
        String sql = "SELECT * FROM V_OLAP_CUBE_PIATA";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            CubePiataView view = new CubePiataView();
            view.setCategorieGen(rs.getString("categorie_gen"));
            view.setCompanie(rs.getString("companie"));
            view.setNrJocuri(rs.getLong("nr_jocuri"));
            view.setPretMediu(rs.getDouble("pret_mediu"));
            view.setAudientaMaximaTotala(rs.getDouble("audienta_maxima_totala"));
            return view;
        });
    }
}