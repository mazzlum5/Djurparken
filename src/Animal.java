public abstract class Animal {

    String name;
    int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
     public boolean isBaby(){
        return age < 2;
     }

     public abstract void makeSound();
    public abstract void eat();
}