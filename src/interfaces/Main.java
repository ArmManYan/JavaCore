package interfaces;

public class Main {
    static void main(String[] args) {

        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();

        hawk.hunt();
        rabbit.flee();

        Fish fish = new Fish();

        fish.flee();
        fish.hunt();

    }
}
