package org.j4di.views;
import lombok.Data;

@Data
public final class AnalizaSentimentView {
    private String numeJoc;
    private Long totalRecenzii;
    private Long scorPozitiv;
    private Long scorNegativ;
    private String verdictComunitate;
}