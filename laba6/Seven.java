
import java.util.Scanner;

public class Seven {
    public static void main(String[] args) {
        Time first = new Time(4, 30);
        Time second = new Time(6, 00);

        int fer = first.toMinuts();
        int sec = second.toMinuts();

        System.out.println(((sec - fer) / 60) + " hours " + ((sec - fer) % 60) + " minuts");
    }
}

class Time{
    int hours;
    int minuts;

    public Time(int hours, int minuts) {
        this.hours = hours;
        this.minuts = minuts;
    }

    public int toMinuts() {
        int result = hours * 60 + minuts;
        return result;
    }
}
