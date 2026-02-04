package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge19Action extends BankomatAction {
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // Annahme: Parameter 1-3 sind feste Auszahlungsoptionen
        theView.setText("Geben Sie den gew�nschten Betrag ein (Delete zum Korrigieren):");
        contents.reset(); // Betragseingabe beginnen, den Code zur�cksetzen wir hier nochmal
    }
}