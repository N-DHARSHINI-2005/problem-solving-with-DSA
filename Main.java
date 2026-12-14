
// printing the doubly linked list in forward and backward
class Node{
    int data;
    Node prev, next;
    Node (int d){
        data = d;
        prev=null;
        next=null;
    }
}
class DoublyLinkedList {
    Node head, tail;
    void insert(int d) {
        Node newNode = new Node(d);
        if(head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    void insertBegin(int d) {
        Node newNode = new Node(d);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    void insertMiddle(int d, int pos){
        if (pos <=1) {
            insertBegin(d);
            return;
        }
        Node temp = head;
        for(int i = 1; i < pos - 1 && temp !=null; i++){
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Invalis position");
            return;
        }
        if (temp == tail) {
            insert(d);
            return;
        }
        Node newNode = new Node(d);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next = newNode;
    }
    void deleteBegin() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }
    void deleteEnd(){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }
    void deleteMiddle(int pos){
        if (head == null || pos< 1) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 1) {
            deleteBegin();
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos - 1 && temp !=null; i++) {
            temp = temp.next;
        }
        if (temp == null || temp.next == null) {
            System.out.println("Invalid position");
            return;
        }
        if (temp.next == tail) {
            deleteEnd();
            return;
        }
        temp.next = temp.next.next;
        temp.next.prev = temp;
    }
    void printForward() {
        Node temp = head;
        while(temp != null) {
            System.out.println(temp.data + "<->");
    temp = temp.next;
        }
        System.out.println("NULL");
}
void printBackward() {
    Node temp = tail;
    while (temp !=null) {
        System.out.println(temp.data+"<->");
        temp = temp.prev;
    }
    System.out.println("NULL");
    }
}
public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        System.out.println("Forward:");
        list.printForward();
        System.out.println("Backward:");
        list.printBackward();
        list.deleteBegin();
        list.deleteEnd();
        list.deleteMiddle(2);
        System.out.println("After Deletion");
        list.printForward();
        System.out.println("Backward:");
        list.printBackward();
    }
}