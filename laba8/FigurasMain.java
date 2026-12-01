package laba8;
import java.util.*;

public class FigurasMain{
    public static void main(String[] args){
        Figuras circle = new Circle(3);
        Figuras ellipse = new Ellipse(3, 5);
        Figuras rec = new Rectangle(4, 5);
        Figuras square = new Square(3);
        Figuras tri = new Triangle(3, 5, 6);

        ArrayList<Figuras> figuras = new ArrayList<>();
        figuras.add(circle);
        figuras.add(ellipse);
        figuras.add(rec);
        figuras.add(square);
        figuras.add(tri);

        for(Figuras figura : figuras ) {
            System.out.println(figura.getArea());
        }

    }
}

abstract class Figuras {
    public abstract double getArea();
    public abstract double getPerimetr();
}

class Circle extends Figuras {
    int r;

    public Circle(int r){
        this.r = r;
    }
    @Override 
    public double getArea(){
        return (r * r * 3.14);
    }
    @Override 
    public double getPerimetr(){
        return (2 * 3.14 * r);
    }
}

class Rectangle extends Figuras {
    int a;
    int b;

    public Rectangle(int a, int b){
        this.a = a;
        this.b = b;
    }
    @Override 
    public double getArea(){
        return (a*b);
    }
    @Override 
    public double getPerimetr(){
        return ((a+b)*2);
    }
}
class Triangle extends Figuras {
    int a;
    int b;
    int c;

    public Triangle(int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override 
    public double getArea(){
        return ((a*b)/2);
    }
    @Override 
    public double getPerimetr(){
        return (a + b + c);
    }
}
class Square extends Figuras {
    int a;

    public Square(int a){
        this.a = a;
    }
    @Override 
    public double getArea(){
        return (a*a);
    }
    @Override 
    public double getPerimetr(){
        return (a*4);
    }
}
class Ellipse extends Figuras {
    int a;
    int b;

    public Ellipse(int a, int b){
        this.a = a;
        this.b = b;
    }
    @Override 
    public double getArea(){
        return (a*b*3.14);
    }
    @Override 
    public double getPerimetr(){
        return ((a+b)*2);
    }
}