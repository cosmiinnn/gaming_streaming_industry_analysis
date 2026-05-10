package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PercentileAudientaViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<PercentileAudientaView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_PERCENTILE_AUDIENTA", (rs, rowNum) -> {
            PercentileAudientaView view = new PercentileAudientaView();
            view.setGenJoc(rs.getString("gen_joc"));
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setSpectatoriMedii(rs.getDouble("spectatori_medii"));
            view.setTopProcentualGen(rs.getDouble("top_procentual_gen"));
            view.setCategoriePerformanta(rs.getString("categorie_performanta"));
            return view;
        });
    }
}