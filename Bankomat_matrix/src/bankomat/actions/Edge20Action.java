package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge20Action extends BankomatAction {
    @Override
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // F�gt die Ziffer zum Betrag hinzu
        contents.getDigit(parameter);

        // Zeigt den aktuellen Betrag unmaskiert an
        theView.setText("Betrag: " + contents.getDigitValue() + " EUR");
    }
}