package DefaultandStaticMethods;

import static java.lang.Math.*;

public class Circle implements Shape {
     double radius;

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public double Area(){
        return Math.PI*pow(radius,2);
    }

}
