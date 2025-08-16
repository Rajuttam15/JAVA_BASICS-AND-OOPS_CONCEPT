/*
 * Demonstration of Constructors in Java
 * -------------------------------------
 * What is a Constructor?
 * - A constructor is a special method in Java that is called when an object is created.
 * - Its main purpose is to initialize the object's attributes and set up any necessary state.
 * 
 * Key Points about Constructors:
 * 1. The constructor's name must be the same as the class name.
 * 2. Constructors do not have a return type (not even void).
 * 3. Constructors can be overloaded (multiple constructors with different parameter lists).
 * 4. If no constructor is defined, Java provides a default constructor.
 * 5. Constructors are essential for creating objects with specific initial states.
 * 
 * Types of Constructors:
 * 1. Default Constructor: No parameters; initializes attributes with default values.
 * 2. Parameterized Constructor: Takes parameters to initialize attributes with specific values.
 * 3. Copy Constructor: Creates a new object as a copy of an existing object.
 *    (Java does not provide a built-in copy constructor; you must define it yourself.)
 */

 public class constructor {
    public static void main(String[] args) {
        // Creating a student using the parameterized constructor
        Students s1 = new Students("John", 20);
        s1.marks = new int[]{85, 90, 78, 88}; // Initializing the marks array
        System.out.println("Student 1: " + s1.name + ", Age: " + s1.age);

        // Creating a student using the deep copy constructor
        Students s2 = new Students(s1); // s2 is a deep copy of s1
        s2.marks = new int[]{95, 92, 88, 90}; // Changing marks for the copied student

        // Printing marks of student 2
        System.out.print("Student 2 marks: ");
        for (int mark : s2.marks) {
            System.out.print(mark + " ");
        }
        System.out.println();

        // Creating a student using the default constructor
        Students s3 = new Students();
        s3.name = "Alice";
        s3.age = 19;
        s3.marks = new int[]{80, 85, 82, 90};
        System.out.println("Student 3: " + s3.name + ", Age: " + s3.age);
    }
}

class Students {
    // Attributes (fields) of the Students class
    String name;   // Name of the student
    int age;       // Age of the student
    int marks[];   // Array to store marks of the student

    // 1. Default Constructor
    // This constructor does not take any parameters.
    // It is called when an object is created without any arguments.
    Students() {
        System.out.println("Default constructor called...");
    }

    // 2. Parameterized Constructor
    // This constructor takes parameters to initialize the object with specific values.
    Students(String name, int age) {
        this.name = name; // 'this' refers to the current object
        this.age = age;
        System.out.println("Parameterized constructor called...");
    }

    // 3. Deep Copy Constructor
    // This constructor creates a new object as a deep copy of an existing object.
    // It copies all attributes, including creating a new array for marks to avoid shared references.
    Students(Students s1) {
        this.name = new String(s1.name); // Deep copy of name (not strictly necessary for String, but shown for completeness)
        this.age = s1.age;
        if (s1.marks != null) {
            this.marks = new int[s1.marks.length]; // Create a new array for marks
            for (int i = 0; i < s1.marks.length; i++) {
                this.marks[i] = s1.marks[i]; // Copy each element
            }
        }
        System.out.println("Deep copy constructor called...");
    }
}

//shallow copy constructor 
