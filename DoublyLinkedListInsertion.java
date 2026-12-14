public class DoublyLinkedListInsertion {
    // Node creation
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    static Node head = null;

    // 1. Insertion at Beginning
    static void insertBeginning(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // 2. Insertion at End
    static void insertEnd(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    // 3. Insertion at Middle
    // Position starts from 1
    static void insertMiddle(int data, int position) {

        if (position < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 1) {
            insertBeginning(data);
            return;
        }

        Node temp = head;

        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;
    }

    // Display Linked List
    static void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Main Method
    public static void main(String[] args) {

        insertBeginning(20);
        insertBeginning(10);

        insertEnd(40);

        insertMiddle(30, 3);

        System.out.println("Doubly Linked List:");
        display();
    }
}

