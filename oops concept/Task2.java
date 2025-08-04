public class Task2 {
    public static void main(String [] args) {
        // Creating instances of Car and Bike
        Vehicle myCar = new Car();
        Vehicle myBike = new Bike(); //polymorphism in action

        // Starting and stopping the car
        myCar.start();
        myCar.stop();

        // Starting and stopping the bike
        myBike.start();
        myBike.stop();
    }
}

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
    void stop() {
        System.out.println("Vehicle is stopping");
    }
}
// Hint: Use @Override and polymorphism.
// Tip: Call super methods where appropriate.

class Car extends Vehicle {
    @Override // @override means that we are overriding the parent class method
    void start() {
        super.start(); //super keyword is used to call the parent class method
        System.out.println("Car is starting");
    }

    @Override 
    void stop() {
        super.stop();
        System.out.println("Car is stopping");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Bike is starting");
    }

    @Override
    void stop() {
        super.stop();
        System.out.println("Bike is stopping");
    }
}