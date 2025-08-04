//Encapsulation is a fundamental concept in object-oriented programming that restricts direct access 
//to an object's data and methods.

//Encapsulation is defined as the wrapping up the data and methods into a single unit called class.
// It is a mechanism that binds together the data (attributes) and the methods (functions) that operate on that data.

// It allows for controlled access through public methods, ensuring that the internal state of an object
// can only be modified in a controlled manner. This helps maintain the integrity of the object's data
// and provides a clear interface for interaction with the object.

// Encapsulation is achieved by declaring class variables as private and providing public getter and setter methods.

// This way, the internal representation of the object is hidden from the outside, and access is only allowed
// through the defined methods, promoting data hiding and abstraction.



// The public class that contains the main method. Its name should match the file name (e.g., Encapsulation.java).
public class Encapsulation {

    // The main entry point for the Java application.
    /**
     * @param args
     */
    public static void main(String[] args) {
        
        // Correctly create an instance (object) of the Pen class using the default constructor.
        final Pen p1 = new Pen();
        
        // Correctly use the public setter methods to assign values to the object's private fields.
        // This is the proper way to modify the object's state from outside the class.
        p1.setColor("Blue");
        p1.setTip("Fine");
        
        // Correctly use the public getter methods to retrieve the values from the object's private fields.
        // This is the proper way to access the object's state.
        System.out.println("Pen color: " + p1.getColor());
        System.out.println("Pen tip: " + p1.getTip());
    }


// A well-encapsulated class. It can be in the same file because it's not declared as 'public'.
class Pen {
    public String color;
    public String tip;

    public String getColor() {
        return color;
    }
    public void setColor(String newColor) {
        this.color = newColor;
    }
    public String getTip() {
        return tip;
    }
    public void setTip(String newTip) {
        this.tip = newTip;
    }
}
}