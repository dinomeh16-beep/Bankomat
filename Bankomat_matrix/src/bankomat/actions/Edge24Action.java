package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge24Action extends BankomatAction {
    @Override
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // [Geld kommt in die Geldlade] [cite: 52, 53]
        theView.setText("Bitte entnehmen Sie das Geld.");
        theView.setGeldladeText(contents.getDigitValue() + " EUR bereit zur Entnahme");
    }
}