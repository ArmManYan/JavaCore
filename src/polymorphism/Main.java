package polymorphism;

public class Main {
    static void main(String[] args) {

        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

        car.go();
        bike.go();
        boat.go();


        System.out.println();

        Vehicle[] vehicles = {car, bike, boat}; /* note! we can not use CAR, BIKE or boat as an array
                                                    cause they don't have anything that matches
                                                    you need to declare array using their similarities
                                                     at this point it is Vehicle. The data type of
                                                     our array is "Vehicle"*/

        for(Vehicle vehicle : vehicles) {
            vehicle.go();
        }
    }
}
