
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {

    Node head = null;
    Node tail = null;

    // Push - Insert at End
    void push(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Pop - Delete at End
    void pop() {
        if (head == null) {
            System.out.println("Stack is Empty");
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return;
        }

        Node temp = head;

        while (temp.next != tail) {
            temp = temp.next;
        }

        temp.next = null;
        tail = temp;
    }

    // Peek - Display Top Element
    void peek() {
        if (head == null) {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("Top Element: " + tail.data);
    }

    // Display Stack
    void display() {
        if (head == null) {
            System.out.println("Stack is Empty");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}

public class StackUsingLinkedList {

    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Stack Elements:");
        s.display();

        System.out.println("Peek Operation:");
        s.peek();

        System.out.println("After Pop:");
        s.pop();
        s.display();

        System.out.println("Peek After Pop:");
        s.peek();
    }
}

