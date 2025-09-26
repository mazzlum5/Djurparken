import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();

        animals.add(new Dog("Bamse", 3));
        animals.add(new Eagle("Sky", 1));
        animals.add(new Shark("Jaws", 5));

        for (Animal animal : animals) {
            animal.makeSound();
            animal.eat();

            if (animal instanceof Swimmable) {
                ((Swimmable) animal).swim();
            }

            if (animal instanceof Flyable) {
                ((Flyable) animal).fly();
            }

            if (animal instanceof Trainable) {
                ((Trainable) animal).performTrick();
            }

            System.out.println(animal.getName() + " is a " + (animal.isBaby() ? "baby." : "grown-up."));
            System.out.println();
        }
    }
}
