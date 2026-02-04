package bankomat.actions;

import bankomat.actions.BankomatAction;
import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class CancelAction extends BankomatAction {

    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        theView.setText("Cancelled, bitte entnehmen Sie Ihre Karte");
        theView.setKartenButtonLabel("Karte rausziehen");
        theView.setKartenText("Karte schaut raus");
        contents.reset();
    }

}
