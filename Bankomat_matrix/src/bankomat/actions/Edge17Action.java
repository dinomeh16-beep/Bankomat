package bankomat.actions;

import bankomat.grafics.BankomatView;
import bankomat.semantics.BankomatSemantics;

public class Edge17Action extends BankomatAction {

    @Override
    public void execute(BankomatSemantics contents, BankomatView theView, int parameter) {
        // Logik f�r den Endzustand, nachdem die Karte entnommen wurde
        theView.setText("Willkommen beim Bankomaten!");
        theView.setKartenButtonLabel("Karte einlegen");
        theView.setKartenText("Kartenschacht leer");

        // Semantik wird bereits bei CancelAction zur�ckgesetzt, aber hier zur Sicherheit.
        // contents.reset();
    }
}