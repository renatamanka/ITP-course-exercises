package laba10.VendingMachine;

import java.util.ArrayList;
import java.util.List;

public class Change {
    public static List<Money> calculateChange(double change) {
        List<Money> result = new ArrayList<>();
        Money[] notes = Money.values();

        for (int i = notes.length - 1; i >= 0; i--) {
            double MoneyCode = notes[i].getMoneyCode();

        while (change >= MoneyCode) {
            result.add(notes[i]);
            change -= MoneyCode;
        }
    }
    return result;
}
}