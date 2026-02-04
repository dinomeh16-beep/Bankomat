package bankomat.semantics;

public class BankomatSemantics {
    private int theValue;     // Aktueller numerischer Wert (bis zu 4 Ziffern)
    private int digitCount;   // Anzahl der eingegebenen Ziffern
    private final int correctCode = 1234; // Der korrekte Code

    public BankomatSemantics() {
        reset();
    }

    public void reset() {
        theValue = 0;
        digitCount = 0;
    }

    // Für die Edge16: Prüfen, ob der eingegebene Code korrekt ist
    public boolean codeIsCorrect() {
        return theValue == correctCode;
    }

    // Ziffer zum Code hinzufügen
    public void getDigit(int dig) {
        if (digitCount < 4) {
            // Beispiel: theValue = 123; dig = 4 -> theValue = 1234
            theValue = theValue * 10 + dig;
            digitCount++;
        }
    }

    // Letzte Ziffer löschen
    public void deleteLastDigit() {
        if (digitCount > 0) {
            // Beispiel: theValue = 1234 -> theValue = 123
            theValue = theValue / 10;
            digitCount--;
        }
    }

    // Gibt die aktuelle Anzahl der eingegebenen Ziffern zurück (nützlich für die View-Anzeige)
    public int getDigitCount() {
        return digitCount;
    }

    public int getDigitValue() {
        return theValue;
    }


}