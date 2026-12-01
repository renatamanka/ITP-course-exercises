import java.lang.Math;

class Shape {
    protected double area;
    protected double perimetr;

    protected double area(){
        return 0;
    }

    protected double perimetr(){
        return 0;
    }
}
class Circle extends Shape {
    protected double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    @Override 
    public double area() {
        return Math.PI * radius * radius;
    }
    @Override 
    public double perimetr() {
        return 2 * 3.14 * radius;
    }
}

class Rectangle extends Shape {
    protected double height;
    protected double weight;

    public Rectangle(double height, double weight) {
        this.height = height;
        this.weight = weight;

    }
    @Override 
    public double area() {
        return weight * height;
    }
    @Override 
    public double perimetr() {
        return 2 * (height + weight);
    }
}
class Squere extends Rectangle {
    public Squere(double side){
    super(side, side);
    }
}

class Triangle extends Shape {
    protected double side_a;
    protected double side_b;
    protected double side_c;
    


    public Triangle(double side_a, double side_b, double side_c) {
        this.side_a = side_a;
        this.side_b = side_b;
        this.side_c = side_c;
        

    }
    @Override 
    public double perimetr() {
        return side_a + side_b + side_c;
    }
    @Override 
    public double area() {
        double p = perimetr() / 2;
        return Math.sqrt(p * (p -side_a)*(p - side_b) * (p - side_c));
    } 
}

class Ellipse extends Shape {
    protected double a;
    protected double b;

    public Ellipse(double a, double b) {
        this.a = a;
        this.b = b;

    }
    @Override 
    public double area() {
        return 3.14 *a*b;
    }
    @Override 
    public double perimetr() {
        return 3.14 * (3 * (a+b) - Math.sqrt((3 * a + b) * (a + 3 * b)));
    }
}

public class Figures {
public static void main(String[] args){
    Circle circle = new Circle(5);
    Rectangle rectangle = new Rectangle(3, 4);
    Squere squere = new Squere(5);
    Ellipse ellipse = new Ellipse(6, 7);

}
}

