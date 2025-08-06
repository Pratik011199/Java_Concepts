package DefaultandStaticMethods;

public class ShapeClient {
    public static void main(String[] args) {
        Circle circle = new Circle(10);
        circle.printArea();
        Circle circle1 = Shape.createCircle(30);
        circle1.printArea();
    }
}
