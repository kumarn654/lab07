

class Cow extends Animal{
    @Override
    void makeSound() {
        System.out.println("Cow Produces Sound");
    }
}
class Cat extends Animal{
    @Override
    void makeSound() {
        System.out.println("Cat Produces Sound");
    }
}
class Dog extends Animal{
    void makeSound(){
        System.out.println("Dog Produces Sound");
    }
}

public class Animal {
    void makeSound(){
        System.out.println("Animal Produces sound");
    }

    public static void main(String[] args){
        Animal cat = new Cat();   //
        Animal cow = new Cow();
        Animal dog = new Dog();

        cat.makeSound(); // call  cat makeSound method
        cow.makeSound();  // call cow make sound method
        dog.makeSound();  // call dog make sound method

    }
}
