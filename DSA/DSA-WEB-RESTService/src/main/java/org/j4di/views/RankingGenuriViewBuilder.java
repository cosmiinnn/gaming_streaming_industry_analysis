package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class RankingGenuriViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<RankingGenuriView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_RANKING_GENURI", (rs, rowNum) -> {
            RankingGenuriView view = new RankingGenuriView();
            view.setGenJoc(rs.getString("gen_joc"));
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setSpectatoriMaximi(rs.getDouble("spectatori_maximi"));
            view.setLocInClasamentGen(rs.getInt("loc_in_clasament_gen"));
            return view;
        });
    }
}