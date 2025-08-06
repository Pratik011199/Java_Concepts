package DefaultandStaticMethods;

public interface Shape {

    double Area();

    default void printArea(){
        System.out.println("Printing the Area of the Shape "+Area());
    }

    static Circle createCircle(double radius){
        return new Circle(radius);
    }
}
