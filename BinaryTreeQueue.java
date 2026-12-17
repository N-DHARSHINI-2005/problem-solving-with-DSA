
import java.util.LinkedList;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

class BinaryTree {

    Node root;

    // Insert using Queue
    void insert(int data) {

        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        LinkedList<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            Node temp = q.poll();

            if (temp.left == null) {
                temp.left = newNode;
                return;
            } else {
                q.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = newNode;
                return;
            } else {
                q.add(temp.right);
            }
        }
    }

    // Level Order Traversal
    void levelOrder() {

        if (root == null) {
            return;
        }

        LinkedList<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            Node temp = q.poll();

            System.out.print(temp.data + " ");

            if (temp.left != null) {
                q.add(temp.left);
            }

            if (temp.right != null) {
                q.add(temp.right);
            }
        }
    }
}

public class BinaryTreeQueue {

    public static void main(String[] args) {

        BinaryTree t = new BinaryTree();

        t.insert(1);
        t.insert(2);
        t.insert(3);
        t.insert(4);
        t.insert(5);
        t.insert(6);
        t.insert(7);

        System.out.println("Level Order Traversal:");

        t.levelOrder();
    }
}
