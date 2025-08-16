package ArrayList;
import java.util.ArrayList;
public class list1 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        // Adding elements to the ArrayList
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Numbers in the list: " + numbers);
        int firstNumber = numbers.get(0);
        System.out.println("First number: " + firstNumber);

        numbers.remove(2);
        System.out.println("After removing element at index 2: " + numbers);

        System.out.println("Size of the list: " + numbers.size());
    }
}
class immutable {
    
}