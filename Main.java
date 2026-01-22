// Abstract Shape Example
// Create an abstract class Shape with an abstract method area().
// Derive classes Circle and Rectangle and implement the area() method in both.
// Input: radius for circle, length and breadth for rectangle
// Output: area of each shape

abstract class Shape{

    //abstract method
    abstract double area();

}
class Circle extends Shape{

    double radius ;

    Circle(double radius){
        this.radius = radius ;
        
    }

    double area(){
       return Math.PI * radius * radius;

    }
}

class Rectangle extends Shape{

    double length;
    double breadth;

    Rectangle(double length , double breadth){

        this.length = length;
        this.breadth = breadth;
    }
        double area(){
    
            return length * breadth;
        }

    }
  

public class Main {
    public static void main(String[] args) {

        Shape c1 = new Circle(7);
        Shape r1 = new Rectangle(43, 11);
        
        
        System.out.println("Area of the Circle is : " + c1.area());
        System.out.println("Area of Rectangle is : " + r1.area());

    }
    
}
