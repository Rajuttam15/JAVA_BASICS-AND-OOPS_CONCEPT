import java.util.*;

public class Stack_implement_LL {
	public static void main(String[] args) {
    Stack s = new Stack(); s.Push(10);
        s.Push(20);
        s.Push(30);
        s.Display(); // Stack elements: 30 20 10 
        System.out.println("Top element is: " + s.peek()); // Top element is: 30
        System.out.println("Popped element is: " + s.Pop()); // Popped element is: 30
        s.Display(); // Stack elements: 20 10 
    }
}

class Stack {
    private Node top;
    
    private class Node {
        int data;
         Node next;

         Node(int data) {
            this.data = data;
            this.next = null;
         }
    }
    public Stack() {
        this.top = null;
    }
    public boolean isEmpty() {
        return top == null;
    }
    public void Push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }
    //O(1)
    public int Pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        int poppedData = top.data;
        top = top.next;
        return poppedData;
    }
    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return top.data;
    }
    public void Display() {
        Node current = top;
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
    
}
