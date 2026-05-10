package org.j4di.views;
import lombok.Data;

@Data
public final class PivotPreturiView {
    private String genJoc;
    private Long totalJocuri;
    private Long jocuriGratuite;
    private Long jocuriBuget;
    private Long jocuriPremium;
}