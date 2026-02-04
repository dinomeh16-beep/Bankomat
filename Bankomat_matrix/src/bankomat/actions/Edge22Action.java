package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge22Action extends BankomatAction {

    @Override
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // Geldlade leeren
        theView.setGeldladeText("0");

        // Bankomat geht in den Startzustand.
        theView.setText("Vielen Dank. Bitte entnehmen Sie Ihre Karte.");
        theView.setKartenButtonLabel("Karte rausziehen");
        theView.setKartenText("Karte schaut raus");

        // Semantik zur�cksetzen
        contents.reset();
    }
}