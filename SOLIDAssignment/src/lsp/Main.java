package lsp;

public class Main {

    public static void feedBird(Bird bird) {
        bird.eat();
    }

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();

        feedBird(sparrow);
        feedBird(penguin);

        sparrow.fly();
        penguin.swim();
    }
}