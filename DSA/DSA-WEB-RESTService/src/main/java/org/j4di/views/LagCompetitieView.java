package org.j4di.views;
import lombok.Data;

@Data
public final class LagCompetitieView {
    private String genJoc;
    private String numeJoc;
    private Double spectatoriMaximi;
    private Double spectatoriLocAnterior;
    private Double deficitRecuperat;
}