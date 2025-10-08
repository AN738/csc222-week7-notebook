public class AnimalMain {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();
        Animal snake = new Snake();
        Animal giraffe = new Giraffe();

        dog.eat();       // Inherited from Animal
        dog.makeSound(); // Dog’s version
        dog.makeMove();

        cat.eat();
        cat.makeSound();
        cat.makeMove();

        snake.eat();
        snake.makeSound();
        snake.makeMove();

        giraffe.eat();
        giraffe.makeSound();
        giraffe.makeMove();

    }//ends our main method/driver
}//ends our AnimalMain class