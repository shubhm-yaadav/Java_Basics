// Create a parent class Shape with a method calculateArea(). Create three child classes: Circle, Rectangle and Square. Override calculateArea() in each class. Store all objects inside an ArrayList<Shape>. Loop through the ArrayList and print the area of every shape.

import java.util.ArrayList;

abstract class shape{
    abstract public double calculateArea();
}
class circle extends shape{
    double radius;
    
    public circle(double radius){
        this.radius = radius;
    }
        public double calculateArea(){
        return  3.14 * radius * radius;
        
    }
}
class rectangle extends shape{
    double length;
    double width;

    public rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    public double calculateArea(){
        double area = length * width;
        return area;

    }
}
class square extends shape{
    double sideup;
    double sidelr;

    public square(double sideup, double sidelr){
        this.sideup = sideup;
        this.sidelr = sidelr;
    }

    public double calculateArea(){
        double area = sideup * sidelr;
        return area;
    }
}
public class shapetest {
    public static void main(String[] args) {
        ArrayList<shape> list = new ArrayList<>();
        list.add(new circle(4));
        list.add(new rectangle());
        list.add(new square());

        
        for(shape shape : list){
            System.out.println( shape.calculateArea());
        }
       
    }
}
