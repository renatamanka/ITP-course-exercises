package laba10.VendingMachine;

public class Machine {
    private double balance = 0;
    private double inserted = 0;

    public void seeMenu() {
        System.out.println("The menu is: ");
        for (Drinks drink: Drinks.values()) {
            System.out.println( "." + drink.getName() + " -$" + drink.getPrice());
        }
        System.out.println("Banknotes allowed: 1, 2, 5, 10, 20, 50, 100");
    }

    public String insertMoney(double yourMoney) {
        if (yourMoney <= 0) {
            System.out.println("Banknotes allowed: 1, 2, 5, 10, 20, 50, 100");
        }
        boolean exists = false;
        for (Money money : Money.values()) {
            if (money.getMoneyCode() == yourMoney) {
                exists = true;
                break;
            }
        }
        if (exists == false) {
            return "Error";
        }
        else {
            
        }
    }
}
