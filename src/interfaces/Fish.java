package interfaces;

public class Fish implements Prey, Predator {

    @Override
    public void flee() {
        System.out.println("*fish is swimming away*");
    }

    @Override
    public void hunt() {
        System.out.println("*fish is hunting*");
    }
}
