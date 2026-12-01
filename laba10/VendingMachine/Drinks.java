package laba10.VendingMachine;
public enum Drinks {
    DOBRI_COLA("Dobri Cola", 2.50),
    DOBRI_LIME("Dobri Lime", 3.00),
    DOBRI_APELSIN("Dobri Apelsin", 3.50);

private final String name;
private final double price;

Drinks(String name, double price) {
    this.name = name;
    this.price = price;
}
public String getName() {
    return name;
}

public double getPrice() {
    return price;
}
}