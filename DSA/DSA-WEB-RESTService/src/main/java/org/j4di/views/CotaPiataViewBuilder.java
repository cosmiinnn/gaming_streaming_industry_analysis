package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class CotaPiataViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<CotaPiataView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_COTA_PIATA", (rs, rowNum) -> {
            CotaPiataView view = new CotaPiataView();
            view.setGenJoc(rs.getString("gen_joc"));
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setSpectatoriMaximi(rs.getDouble("spectatori_maximi"));
            view.setTotalSpectatoriGen(rs.getDouble("total_spectatori_gen"));
            view.setCotaPiataProcente(rs.getDouble("cota_piata_procente"));
            return view;
        });
    }
}