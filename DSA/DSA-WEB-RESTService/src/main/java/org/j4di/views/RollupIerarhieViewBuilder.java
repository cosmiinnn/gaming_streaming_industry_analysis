package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class RollupIerarhieViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<RollupIerarhieView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_ROLLUP_IERARHIE", (rs, rowNum) -> {
            RollupIerarhieView view = new RollupIerarhieView();
            view.setDezvoltator(rs.getString("dezvoltator"));
            view.setJoc(rs.getString("joc"));
            view.setAudientaMedie(rs.getDouble("audienta_medie"));
            return view;
        });
    }
}