//Abstration in Java - it is a process of hiding the implementation details and showing only the essential features of the object.
// Abstraction can be achieved using abstract classes and interfaces.
// An abstract class is a class that cannot be instantiated on its own and is meant to be subclassed.
// It can contain abstract methods (without a body) and concrete methods (with a body).
// An abstract method is a method that is declared without an implementation.


/*
Abstract Car Class - Provides both abstract methods (WHAT to do) 
and concrete methods (HOW to do common operations).
Unlike interfaces, abstract classes can have:
- Abstract methods (must be implemented by child classes)
- Concrete methods (already implemented, can be inherited)
- Instance variables
- Constructors
*/
abstract class AbstractCar {
    // Common properties for all cars
    protected String brand;
    protected String model;
    protected boolean isEngineOn = false;
    protected int currentSpeed = 0;
    protected int fuel = 100;

    // Constructor
    public AbstractCar(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Abstract methods - Child classes MUST implement these 
    public abstract void startEngine();
    public abstract void accelerate();
    public abstract void getEngineSound();

    // Concrete methods - Already implemented, can be inherited as-is
    public void brake() {
        currentSpeed -= 15;
        if (currentSpeed < 0) currentSpeed = 0;
        System.out.println(brand + " " + model + " : Braking! Speed: " + currentSpeed + " km/h");
    }

    public void stopEngine() {
        isEngineOn = false;
        currentSpeed = 0;
        System.out.println(brand + " " + model + " : Engine turned off.");
    }

    // Common utility method
    public void displayStatus() {
        System.out.println("=== " + brand + " " + model + " Status ===");
        System.out.println("Engine: " + (isEngineOn ? "ON" : "OFF"));
        System.out.println("Speed: " + currentSpeed + " km/h");
        System.out.println("Fuel: " + fuel + "%");
        System.out.println();
    }
}

/*
Concrete implementation of SportsCar
*/
class SportsCar extends AbstractCar {
    
    public SportsCar(String brand, String model) {
        super(brand, model); // Call parent constructor
    }

    @Override
    public void startEngine() {
        isEngineOn = true;
        fuel -= 2;
        System.out.println(brand + " " + model + " : Sports engine ROARS to life! 🏎️");
    }

    @Override
    public void accelerate() {
        if (!isEngineOn) {
            System.out.println(brand + " " + model + " : Start the engine first!");
            return;
        }
        currentSpeed += 30; // Sports cars accelerate faster
        fuel -= 3;
        System.out.println(brand + " " + model + " : ZOOM! Speed: " + currentSpeed + " km/h");
    }

    @Override
    public void getEngineSound() {
        System.out.println(brand + " " + model + " : VROOOOM! 🔥");
    }
}



// Main class to demonstrate
public class AbstractionWithClass {
    public static void main(String[] args) {
        
        // Cannot create object of abstract class directly
        // AbstractCar car = new AbstractCar(); // This would give compilation error
        
        // But can create objects of concrete classes
        AbstractCar sportsCar = new SportsCar("Ferrari", "F8");
        
        System.out.println("=== SPORTS CAR DEMO ===");
        sportsCar.startEngine();
        sportsCar.getEngineSound();
        sportsCar.accelerate();
        sportsCar.accelerate();
        sportsCar.brake();
        sportsCar.displayStatus(); // Inherited method
        sportsCar.stopEngine();
        
      
        
        
    }
}



//In Abstract class cannot create an instance(object) of the class.
// It is used to provide a base for subclasses to extend and implement the abstract methods.
