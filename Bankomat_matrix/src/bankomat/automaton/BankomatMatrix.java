package bankomat.automaton;

import bankomat.actions.*; // Importiere alle Actions
import bankomat.edges.*;

import static bankomat.automaton.BankomatEvent.*;
import static bankomat.automaton.BankomatState.*;

public class BankomatMatrix {
    private final BankomatEdge[][] automatonEdgeMatrix = new BankomatEdge[BankomatState.values().length][BankomatEvent.values().length];

    // ... resetMatrix() und putEdge() Methoden bleiben unver�ndert ...

    public BankomatMatrix() {
        resetMatrix();
        defineMatrix();
    }

    private void resetMatrix() {
        for (BankomatState x: BankomatState.values())
            for (BankomatEvent y: BankomatEvent.values()) {
                automatonEdgeMatrix[x.ordinal()][y.ordinal()] = null;
            }
    }

    private void putEdge(BankomatState state, BankomatEvent event, BankomatEdge edge){
        if ( automatonEdgeMatrix[state.ordinal()][event.ordinal()] != null) {
            System.out.println("WARNING: Overwriting existing edge at " + state + ", " + event );
        }
        automatonEdgeMatrix[state.ordinal()][event.ordinal()] = edge;
    }

    public BankomatEdge getEdge(BankomatState state, BankomatEvent event) {
        return automatonEdgeMatrix[state.ordinal()][event.ordinal()];
    }

    ////////////////////////////////////////////////////////////////////
    //////////////// PUT YOUR AUTOMATON HERE !!!!!!!!!!!!!!!!!!!!!!!!!!!
    ////// vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv ////////////
    private void defineMatrix() {
        // Edge 1: START -> CARD -> DIG0 (Willkommen, Code eingeben)
        putEdge(START, CARD, new BankomatEdge(1, DIG0, new Egde1Action()) );

        // Zifferneingabe (Edges 2, 3, 4, 5)
        putEdge(DIG0, DIGIT, new BankomatEdge(2, DIG1, new Egde2Action()) ); // 1. Ziffer
        putEdge(DIG1, DIGIT, new BankomatEdge(3, DIG2, new Egde2Action()) ); // 2. Ziffer
        putEdge(DIG2, DIGIT, new BankomatEdge(4, DIG3, new Egde2Action()) ); // 3. Ziffer
        putEdge(DIG3, DIGIT, new BankomatEdge(5, DIG4, new Egde2Action()) ); // 4. Ziffer

        // Cancel w�hrend der Codeeingabe (Edges 7, 8, 9, 10, 11)
        putEdge(DIG0, CANCEL, new BankomatEdge(7, CANC, new CancelAction()) );
        putEdge(DIG1, CANCEL, new BankomatEdge(8, CANC, new CancelAction()) );
        putEdge(DIG2, CANCEL, new BankomatEdge(9, CANC, new CancelAction()) );
        putEdge(DIG3, CANCEL, new BankomatEdge(10, CANC, new CancelAction()) );
        putEdge(DIG4, CANCEL, new BankomatEdge(11, CANC, new CancelAction()) );

        // Delete (DEL) w�hrend der Codeeingabe (Edges 12, 13, 14, 15)
        putEdge(DIG1, DELETE, new BankomatEdge(12, DIG0, new DeleteAction()) ); // L�scht 1. Ziffer
        putEdge(DIG2, DELETE, new BankomatEdge(13, DIG1, new DeleteAction()) ); // L�scht 2. Ziffer
        putEdge(DIG3, DELETE, new BankomatEdge(14, DIG2, new DeleteAction()) ); // L�scht 3. Ziffer
        putEdge(DIG4, DELETE, new BankomatEdge(15, DIG3, new DeleteAction()) ); // L�scht 4. Ziffer

        // Edge 16: ENTER nach 4 Ziffern (DIG4) -> Bedingt: M1 oder CANC
        putEdge(DIG4, ENTER, new BankomatEdge16CorrectCode() );

        // Edge 17: CANCEL von CANC (nimmt Karte)
        putEdge(CANC, CANCEL, new BankomatEdge(17, START, new Edge17Action()) ); // Edge 17: CANC -> CANCEL -> START (Karte rausziehen)

        // Edge 18: CANCEL von M1 -> CANC (Karte springt raus)
        putEdge(M1, CANCEL, new BankomatEdge(18, CANC, new Edge18Action()) );

        // Edge 22: PAY1 -> ENTER -> START (Geld kommt raus, Karte springt raus)
        putEdge(PAY1, ENTER, new BankomatEdge(22, START, new Edge22Action()) );

        putEdge(M1, DIGIT, new BankomatEdge(19, M2, new Edge19Action()) );

        // Edge 20: M2 -> DIGIT -> M2 (Betrag eingeben)
        putEdge(M2, DIGIT, new BankomatEdge(20, M2, new Edge20Action()) );

        // Edge 21: M2 -> DELETE -> M2 (Letzte Ziffer l�schen)
        putEdge(M2, DELETE, new BankomatEdge(21, M2, new DeleteAction()) );

        // Edge 23: M2 -> ENTER -> PAY1 (Transaktion gesiegelt)
        putEdge(M2, ENTER, new BankomatEdge(23, PAY1, new Edge23Action()) );

        // Edge 24: PAY1 -> MONEY -> PAY2 (Geld kommt in die Geldlade)
        putEdge(PAY1, MONEY, new BankomatEdge(24, PAY2, new Edge24Action()) );

        // Edge 25: PAY2 -> CARD -> START (Karte entnommen, Geld entnommen -> Start)
        // [PAY2 ist der Zustand, in dem Geld in der Lade liegt. Wenn die Karte entnommen wird, ist die Transaktion beendet]
        putEdge(PAY2, CARD, new BankomatEdge(25, START, new Edge25Action()) );

    }
    /////// ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ /////////
    ///////////////////////////////////////////////////////////////////
}