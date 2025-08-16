import java.util.*;

public class Queue_implement_LL {
    public static void main(String[] args) {
        queue q = new queue();
        q.push(10);
        q.push(20);
        q.push(30);
        q.display(); // Queue elements: 10 20 30
        System.out.println("Front element is: " + q.peek()); // Front element is: 10
        q.pop(); // Popped element: 10
        q.display(); // Queue elements: 20 30
    }
}
class queue {
    private Node start;
    private Node end;

    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public queue() {
        this.start = null;
        this.end = null;
    }
   public boolean isEmpty() {
        return start == null;
    }
    public void push(int data) {
        Node newNode = new Node(data);
        if (end == null) {
            start = end = newNode;
        } else {
            end.next = newNode;
            end = newNode;
        }
    }
    public void pop() {
         if (isEmpty()) {
            throw new EmptyStackException();
        }
        int poppedData = start.data;
        start = start.next;
        if (start == null) {
            end = null; // Queue is now empty

        }
        System.out.println("Popped element: " + poppedData);


    }
    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return start.data;
    }
    public void display() {
        Node current = start;
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
    }
    

}