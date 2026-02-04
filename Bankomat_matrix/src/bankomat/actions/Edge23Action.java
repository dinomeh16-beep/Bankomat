package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge23Action extends BankomatAction {
    @Override
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // Transaktion ist gesiegelt: Kein Cancel mehr m�glich [cite: 41, 47]
        theView.setText("Transaktion gesichert. Karte kann entnommen werden.");
        theView.setKartenButtonLabel("Karte entnehmen");

        // Simuliert, dass das Geld jetzt in die Geldlade gelegt wird
        theView.setGeldladeText(contents.getDigitValue() + " EUR bereit");
    }
}