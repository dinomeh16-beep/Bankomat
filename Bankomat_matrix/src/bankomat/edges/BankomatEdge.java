package bankomat.edges;

import bankomat.actions.BankomatAction;
import bankomat.automaton.BankomatState;
import bankomat.semantics.BankomatSemantics;

public class BankomatEdge {
    private int edgeNumber;
    private BankomatState nextState;
    // Wichtig: Muss protected sein, damit Unterklassen (BankomatEdge16CorrectCode) es �berschreiben k�nnen
    protected BankomatAction theAction;

    public BankomatEdge(int n, BankomatState state, BankomatAction action) {
        edgeNumber = n;
        nextState = state;
        theAction = action;
    }

    public BankomatState getNextState(BankomatSemantics x) {
        return nextState;
    }

    public BankomatAction getAction() {
        return theAction;
    }

    public int getEdgeNumber() {
        return edgeNumber;
    }

    // ACHTUNG: Die Methode setAction muss den Typ "BankomatAction" als Parameter verwenden.
    // Das war ein Fehler in deinem Originalcode.
    protected void setAction(BankomatAction action) {
        theAction = action;
    }
}