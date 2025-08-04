//Inheritance is the mechanism in Java by which one class can inherit the fields and methods of another class.

public class Inheritance {
    public static void main (String [] args) {
        Fish shark = new Fish();
        shark.color = "Blue";
        shark.fins = 2;
        shark.eat();
        shark.breathe();
        shark.swim();
        System.out.println("Color of the shark: " + shark.color);
        System.out.println("Number of fins: " + shark.fins);
        System.out.println();
        Whale blue_whale = new Whale();
        blue_whale.color = "Grey";
        blue_whale.size = 30;
        blue_whale.sizeOfWhale();
        System.out.println("Color of the whale: " + blue_whale.color);
        System.out.println("Size of the whale: " + blue_whale.size);
        System.out.println();

        Dog dog = new Dog();
        dog.color = "Brown";
        dog.breed = "Labrador";
        System.out.println("Color of the dog: " + dog.color);
        System.out.println("Breed of the dog: " + dog.breed);

    }
} 
class Animal {
    String color; 

    void eat() {
        System.out.println("Animal is eating");
    }
    void breathe() {
        System.out.println("Animal is breathing");
    }
}
//derived class and single level inheritance
class Fish extends Animal {
    int fins;
    void swim() {
        System.out.println("Fish is swimming");
    }

}
// multilevel inheritance
class Whale extends Fish {
    int size;
    void sizeOfWhale() {
        System.out.println("Whale is large");
    }
}
//hierarchical inheritance
class Dog extends Animal {
    String breed;
    void bark() {
        System.out.println("Dog is barking");
    }
}