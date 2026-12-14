
class SortBitonicDLL {

    // Node creation
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    static Node head = null;

    // Insert node at end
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
        newNode.prev = temp;
    }

    // Sort Bitonic Doubly Linked List
    static void sortBitonic() {

        if (head == null || head.next == null) {
            return;
        }

        // Find decreasing part
        Node current = head;

        while (current.next != null &&
               current.data <= current.next.data) {
            current = current.next;
        }

        // Split the list
        Node second = current.next;

        if (second == null) {
            return;
        }

        current.next = null;
        second.prev = null;

        // Reverse second half
        Node prev = null;
        Node curr = second;

        while (curr != null) {

            Node next = curr.next;

            curr.next = prev;
            curr.prev = next;

            prev = curr;
            curr = next;
        }

        second = prev;

        // Merge two sorted lists
        head = merge(head, second);
    }

    // Merge two sorted doubly linked lists
    static Node merge(Node first, Node second) {

        if (first == null) {
            return second;
        }

        if (second == null) {
            return first;
        }

        if (first.data <= second.data) {

            first.next = merge(first.next, second);

            if (first.next != null) {
                first.next.prev = first;
            }

            first.prev = null;

            return first;

        } else {

            second.next = merge(first, second.next);

            if (second.next != null) {
                second.next.prev = second;
            }

            second.prev = null;

            return second;
        }
    }

    // Display linked list
    static void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Main method
    public static void main(String[] args) {

        insert(1);
        insert(4);
        insert(5);
        insert(7);
        insert(6);
        insert(3);
        insert(2);

        System.out.println("Before Sorting:");
        display();

        sortBitonic();

        System.out.println("After Sorting:");
        display();
    }
}
