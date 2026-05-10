package org.j4di.views;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AnalizaSentimentViewBuilder {
    @Autowired private JdbcTemplate jdbcTemplate;
    public List<AnalizaSentimentView> build() {
        return jdbcTemplate.query("SELECT * FROM V_ANALIZA_SENTIMENT_MONGO", (rs, rowNum) -> {
            AnalizaSentimentView view = new AnalizaSentimentView();
            view.setNumeJoc(rs.getString("nume_joc"));
            view.setTotalRecenzii(rs.getLong("total_recenzii"));
            view.setScorPozitiv(rs.getLong("scor_pozitiv"));
            view.setScorNegativ(rs.getLong("scor_negativ"));
            view.setVerdictComunitate(rs.getString("verdict_comunitate"));
            return view;
        });
    }
}