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
    public static void main(String[] args) {
        // Create a Pen object
        Pen myPen = new Pen();
        
        // Set values using setter methods (controlled access)
        myPen.setColor("Blue");
        myPen.setTip("Fine");
        
        // Get values using getter methods
        System.out.println("Pen color: " + myPen.getColor());
        System.out.println("Pen tip: " + myPen.getTip());
        
        // Direct access to fields is not possible due to private access modifier
        // myPen.color = "Red";  // This would cause a compilation error
    }
}

// A properly encapsulated class
class Pen {
    // Private instance variables (data hiding)
    private String color;
    private String tip;
    
    // Default constructor
    public Pen() {
        this.color = "Black"; // Default color
        this.tip = "Medium";  // Default tip
    }
    
    // Parameterized constructor
    public Pen(String color, String tip) {
        this.color = color;
        this.tip = tip;
    }
    
    // Public getter method for color
    public String getColor() {
        return color;
    }
    
    // Public setter method for color with validation
    public void setColor(String newColor) {
        if (newColor != null && !newColor.trim().isEmpty()) {
            this.color = newColor;
        } else {
            System.out.println("Invalid color! Color not changed.");
        }
    }
    
    // Public getter method for tip
    public String getTip() {
        return tip;
    }
    
    // Public setter method for tip with validation
    public void setTip(String newTip) {
        if (newTip != null && !newTip.trim().isEmpty()) {
            this.tip = newTip;
        } else {
            System.out.println("Invalid tip! Tip not changed.");
        }
    }
    
    // Additional method to display pen information
    public void displayPenInfo() {
        System.out.println("Pen Details - Color: " + color + ", Tip: " + tip);
    }
}
