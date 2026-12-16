
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {

    Node head = null;
    Node tail = null;

    // Enqueue - Insert at End
    void enqueue(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Dequeue - Delete at Beginning
    void dequeue() {
        if (head == null) {
            System.out.println("Queue is Empty");
            return;
        }

        head = head.next;

        if (head == null) {
            tail = null;
        }
    }

    // Peek - Display Front Element
    void peek() {
        if (head == null) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Front Element: " + head.data);
    }

    // Display Queue
    void display() {
        if (head == null) {
            System.out.println("Queue is Empty");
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

public class QueueUsingLinkedList {

    public static void main(String[] args) {

        Queue q = new Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        System.out.println("Queue Elements:");
        q.display();

        System.out.println("Peek Operation:");
        q.peek();

        System.out.println("After Dequeue:");
        q.dequeue();
        q.display();

        System.out.println("Peek After Dequeue:");
        q.peek();
    }
}

