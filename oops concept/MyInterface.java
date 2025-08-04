//interface is a reference type in Java, similar to class, that can contain only constants, method signatures, default methods, static methods, and nested types.
//Interfaces cannot contain instance fields or constructors.
//Interfaces cannot be instantiated directly, but they can be implemented by classes.
//Interface properties:
//1. Interfaces can contain method signatures (abstract methods) but cannot provide implementations.
//2. All methods in an interface are implicitly public and abstract.
//3. Interfaces can contain constants (static final variables).
//4. A class can implement multiple interfaces, allowing for multiple inheritance of type.
//5. Used to acheive total abstraction in java.


public class MyInterface {
    public static void main(String[] args) {
        // Create instances of chess pieces
        chessPlayer queen = new Queen();
        chessPlayer king = new King();
        chessPlayer bishop = new Bishop();

        // Call the moves method on each piece
        queen.moves();
        king.moves();
        bishop.moves();
    }
}
interface chessPlayer{
    void moves();
}

class Queen implements chessPlayer {
   public void moves() {
         System.out.println("Queen can move any number of squares in any direction.");
   }
}
class King implements chessPlayer {
   public void moves() {
         System.out.println("King can move one square in any direction.");
   }
}
class Bishop implements chessPlayer {
   public void moves() {
         System.out.println("Bishop can move any number of squares diagonally.");
   }
}
