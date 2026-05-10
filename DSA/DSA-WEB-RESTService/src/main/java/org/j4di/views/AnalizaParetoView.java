package org.j4di.views;
import lombok.Data;

@Data
public final class AnalizaParetoView {
    private String genJoc;
    private String numeJoc;
    private Double audienta;
    private Double procentCumulatDinPiata;
    private String clasificarePareto;
}