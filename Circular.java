class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
    }
}

class CircularLinkedList{
    Node head;
    Node tail;

    void insertAtBegining(int data){
        Node nn = new Node(data);

        if(head==null){
            head =nn;
            tail =nn;
            tail.next= head;
            return;
        }

        nn.next =head;
        head =nn;
        tail.next=head;
    }

    void insertAtEnd(int data){
        Node nn = new Node(data);

        if(head==null){
            head =nn;
            tail =nn;
            tail.next= head;
            return;
        }

        tail.next =head;
        tail =nn;
        tail.next=head;
    }

    void display(){
        if(head==null){
            System.out.print("List is Empty");
            return;
        }

        Node temp = head;

        do{
            System.out.print(temp.data + "->");
            temp =temp.next;
        } while(temp!=head);

        System.out.print("(connected with HEAD)");
    }
}
class Circular{
    public static void main(String[]args){
        CircularLinkedList cll=new CircularLinkedList();

        cll.insertAtBegining(10);
        cll.insertAtBegining(20);
        cll.insertAtBegining(30);
        cll.insertAtBegining(40);
        cll.insertAtBegining(50);

        cll.display();
    }
}