package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class LagCompetitieViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<LagCompetitieView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_LAG_COMPETITIE", (rs, rowNum) -> {
            LagCompetitieView view = new LagCompetitieView();
            view.setGenJoc(rs.getString("gen_joc"));
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setSpectatoriMaximi(rs.getDouble("spectatori_maximi"));
            view.setSpectatoriLocAnterior(rs.getDouble("spectatori_loc_anterior"));
            view.setDeficitRecuperat(rs.getDouble("deficit_recuperat"));
            return view;
        });
    }
}