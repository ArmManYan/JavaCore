package abstraction;

public class Main {
    static void main(String[] args) {

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(5, 4);
        Rectangle rectangle = new Rectangle(10, 11);

        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
    }
}
