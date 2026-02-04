package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge16CorrectAction extends BankomatAction {
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        theView.setText("Code korrekt. W�hlen Sie aus:");
        theView.setKartenButtonLabel("Karte entnehmen"); // Karte springt bei Edge 18 raus
        contents.reset(); // Code ist best�tigt, kann zur�ckgesetzt werden
    }
}