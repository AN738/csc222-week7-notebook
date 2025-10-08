// Snake.java
public class Snake extends Animal {
    @Override

    public void eat() {
        super.eat();
        System.out.println("A snake eats bugs");
    }


    public void makeSound() {
        System.out.println("A snake hisses");
    }
    public void makeMove() {
        System.out.println("A snake Slithers!");
    }

}