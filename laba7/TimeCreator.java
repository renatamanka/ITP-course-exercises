package laba7;
import java.util.*;

public class TimeCreator{
    public static void main(String[] args){
        Time first = new Time(5);
        Time second = new Time(5, 30);
        Time third = new Time(5, 30, 45);

        System.out.println(second.inc().inc());
        System.out.println(third.inc().inc());

        System.out.println(third.inSec()-second.inSec());
        
    }
}

class Time {
    int hours;
    int minutes;
    int seconds;

    public Time(int hours, int minutes, int seconds){
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }
    public Time(int hours, int minutes){
        this.hours = hours;
        this.minutes = minutes;
    }
    public Time(int hours){
        this.hours = hours;
    }

    public Time inc(){
        if (seconds != 59) {
            seconds += 1;
            
        } else {
            if (minutes != 59) {
                seconds = 0;
                minutes += 1;
            } else {
                seconds = 0;
                minutes = 0;
                hours += 1;
            }
        }
       return this; 
    }
    @Override 
    public String toString() {
        return hours + ":" + minutes + ":" + seconds;
    }
    public int inSec() {
        return (hours*3600 + minutes*60 + seconds);
    }
}
