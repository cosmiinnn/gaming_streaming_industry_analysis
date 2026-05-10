package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class PivotPreturiViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<PivotPreturiView> build() {
        return jdbcTemplate.query("SELECT * FROM V_OLAP_PIVOT_PRETURI", (rs, rowNum) -> {
            PivotPreturiView view = new PivotPreturiView();
            view.setGenJoc(rs.getString("gen_joc"));
            view.setTotalJocuri(rs.getLong("total_jocuri"));
            view.setJocuriGratuite(rs.getLong("jocuri_gratuite"));
            view.setJocuriBuget(rs.getLong("jocuri_buget"));
            view.setJocuriPremium(rs.getLong("jocuri_premium"));
            return view;
        });
    }
}