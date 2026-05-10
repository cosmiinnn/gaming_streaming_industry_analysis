package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AnalizaParetoViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<AnalizaParetoView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_ANALIZA_PARETO", (rs, rowNum) -> {
            AnalizaParetoView view = new AnalizaParetoView();
            view.setGenJoc(rs.getString("gen_joc"));
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setAudienta(rs.getDouble("audienta"));
            view.setProcentCumulatDinPiata(rs.getDouble("procent_cumulat_din_piata"));
            view.setClasificarePareto(rs.getString("clasificare_pareto"));
            return view;
        });
    }
}