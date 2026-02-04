package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge25Action extends BankomatAction {
    @Override
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // Reset der View und Semantik nach dem Ende der Transaktion
        theView.setText("Vielen Dank und Auf Wiedersehen!");
        theView.setKartenButtonLabel("Karte einlegen");
        theView.setKartenText("Kartenschacht leer");
        theView.setGeldladeText("0 EUR"); // Geld gilt als entnommen

        contents.reset();
    }
}
