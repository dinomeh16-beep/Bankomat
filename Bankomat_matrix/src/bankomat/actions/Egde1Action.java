package bankomat.actions;

import bankomat.actions.BankomatAction;
import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Egde1Action extends BankomatAction {

    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        theView.setText("Willkommen, bitte geben Sie Ihren Code ein");
        contents.reset();
    }
}
