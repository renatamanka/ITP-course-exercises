package laba8;

public class Animal {
        private String name;
        public int height;
        public int weight;
        public String color;
    public Animal(String name, int height, int weight, String color){
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.color = color;
    }
    public void eat(){
        System.out.println(name + " is eating");
    }
    public void sleep(){
        System.out.println(name + " is sleeping");
    }
    public void makeSound(){
         System.out.println("Animal is screaming! Run!");
    }
}
