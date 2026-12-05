package abstraction;

public class Rectangle extends Shape {

    double length;
    double weigth;

    Rectangle(double length, double weigth) {
        this.length = length;
        this.weigth = weigth;
    }

    @Override
    double area() {
        return length * weigth;
    }
}
