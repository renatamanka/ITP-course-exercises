package laba10.VendingMachine;
public enum Money {
    ONE (1),
    TWO (2),
    FIVE (5),
    TEN (10),
    TWENTY (20),
    FIFTY (50),
    HUNDRED (100);
private final int MoneyCode;

Money(int MoneyCode) {
    this.MoneyCode = MoneyCode;
}
public int getMoneyCode() {
    return this.MoneyCode;
}
}
