package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge18Action extends BankomatAction {
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        theView.setText("Transaktion abgebrochen. Bitte entnehmen Sie Ihre Karte.");
        theView.setKartenButtonLabel("Karte rausziehen");
        theView.setKartenText("Karte schaut raus");
        contents.reset();
    }
}