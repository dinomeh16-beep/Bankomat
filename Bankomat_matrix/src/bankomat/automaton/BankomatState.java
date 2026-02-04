package bankomat.automaton;

public enum BankomatState {
    START,
    CANC, // Cancel State
    DIG0, // Warten auf 1. Ziffer (Start nach Karte einlegen)
    DIG1, // 1. Ziffer eingegeben
    DIG2, // 2. Ziffer eingegeben
    DIG3, // 3. Ziffer eingegeben
    DIG4, // 4. Ziffer eingegeben
    M1,   // Men� 1 (Nach korrektem Code)
    M2,   // Men� 2 (Optionen)
    PAY1, // Geldtransaktion besiegelt (vor Geldausgabe)
    PAY2  // Geldlade offen
}
