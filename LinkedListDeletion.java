public class LinkedListDeletion {

    // Node creation
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head = null;

    // Insert at End (to create the list)
    static void insert(int data) {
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
    }

    // 1. Deletion at Beginning
    static void deleteBeginning() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head = head.next;
    }

    // 2. Deletion at End
    static void deleteEnd() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    // 3. Deletion at Middle (Position)
    static void deleteMiddle(int position) {

        if (head == null || position < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 1) {
            deleteBeginning();
            return;
        }

        Node temp = head;

        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Invalid position");
            return;
        }

        temp.next = temp.next.next;
    }

    // Display Linked List
    static void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Main Method
    public static void main(String[] args) {

        insert(10);
        insert(20);
        insert(30);
        insert(40);
        insert(50);

        System.out.println("Original Linked List:");
        display();

        deleteBeginning();
        System.out.println("After Deletion at Beginning:");
        display();

        deleteEnd();
        System.out.println("After Deletion at End:");
        display();

        deleteMiddle(2);
        System.out.println("After Deletion at Middle:");
        display();
    }
}

