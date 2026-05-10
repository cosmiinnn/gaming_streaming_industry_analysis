package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class NtileTiersViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<NtileTiersView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_NTILE_TIERS", (rs, rowNum) -> {
            NtileTiersView view = new NtileTiersView();
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setDezvoltator(rs.getString("dezvoltator"));
            view.setSpectatoriMedii(rs.getDouble("spectatori_medii"));
            view.setTierAudienta(rs.getInt("tier_audienta"));
            return view;
        });
    }
}