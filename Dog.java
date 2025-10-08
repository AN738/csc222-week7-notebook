// Dog.java
public class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }

    public void makeMove() {
        System.out.println("A dog tuns on four legs");
    }
}