package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class DeleteAction extends BankomatAction {
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        contents.deleteLastDigit();
        // Anzeige aktualisieren (z.B. ein * weniger)
        String stars = "*".repeat(contents.getDigitCount());
        theView.setText("Code: " + stars);
    }
}