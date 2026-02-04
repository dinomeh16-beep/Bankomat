package bankomat.edges;

import bankomat.actions.BankomatAction;
import bankomat.actions.Edge16CorrectAction; // Import der Action
import bankomat.actions.Edge16WrongAction; // Import der Action
import bankomat.automaton.BankomatState;
import bankomat.semantics.BankomatSemantics;

// Die Edge16 hat die Bedingung: Enter & Code falsch ODER Enter & Code korrekt
public class BankomatEdge16CorrectCode extends BankomatEdge{

    public BankomatEdge16CorrectCode() {
        // Edge 16 ben�tigt keinen festen Folgezustand, da dieser von der Semantik abh�ngt.
        super(16, null, null);
    }

    // Achtung: setAction in BankomatEdge muss public oder die Methode in BankomatEdge muss
    // die Action im super() Konstruktor des BankomatEdge16CorrectCode setzen.
    // Wir nehmen an, die setAction Methode in BankomatEdge ist entweder protected oder package-private.
    // Ich muss die setAction in BankomatEdge auf protected setzen, damit sie hier zugreifbar ist.

    @Override // Override der getNextState Methode
    public BankomatState getNextState(BankomatSemantics x) {
        if (x.codeIsCorrect()) {
            // Wenn der Code korrekt ist (Enter & {Code korrekt})
            this.theAction = new Edge16CorrectAction(); // Direktes Setzen der geerbten Action
            return BankomatState.M1; // Zustand M1 (Men�)
        } else {
            // Wenn der Code falsch ist (Enter & {Code falsch})
            this.theAction = new Edge16WrongAction(); // Direktes Setzen der geerbten Action
            return BankomatState.CANC; // Zustand CANC (Karte raus)
        }
    }

    // Erg�nzung: Wir ben�tigen die Action in der Basisklasse BankomatEdge
    // public BankomatAction getAction() { return theAction; }
    // Da this.theAction verwendet wird, gehe ich davon aus, dass theAction in BankomatEdge protected ist.
}


