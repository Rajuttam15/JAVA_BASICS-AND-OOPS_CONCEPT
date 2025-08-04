public class Main {
    public static void main(String args[]) {

        // --- Core Concepts Illustrated ---
        // get function is used to get the value of a variable (Accessor)
        // set function is used to set the value of a variable (Mutator)
        // 'this' keyword is used to refer to the current object
        // 'private' keyword restricts access, enforcing encapsulation

        // Create a Pen object (instantiation)
        Pen p1 = new Pen();

        // Use setter methods to modify the object's state
        p1.setColor("Blue");
        p1.setTip("Fine");

        // Use getter methods to access the object's state
        System.out.println("Pen color: " + p1.getColor());
        System.out.println("Pen tip: " + p1.getTip());
    }
}

    class Pen {
        private String color;
        private String tip;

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



