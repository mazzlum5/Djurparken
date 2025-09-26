public class Dog extends Animal implements Trainable  {
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void makeSound() {
        System.out.println("Dog (" + name + ") says: Woof!");
    }

    @Override
    public void eat() {
        System.out.println("Dog (" + name + ") eats: dog food.");
    }

    @Override
    public void performTrick() {
        System.out.println("Dog (" + name + ") rolls over!");
    }
}
