import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class BinaryTreeNodeCount {

    Node root;

    void count() {

        java.util.Queue<Node> q = new LinkedList<>();

        q.add(root);

        int count = 0;

        while (!q.isEmpty()) {

            Node temp = q.poll();

            count++;

            if (temp.left != null) {
                q.add(temp.left);
            }

            if (temp.right != null) {
                q.add(temp.right);
            }
        }

        System.out.println(count);
    }

    public static void main(String[] args) {

        BinaryTreeNodeCount t = new BinaryTreeNodeCount();

        t.root = new Node(1);
        t.root.left = new Node(2);
        t.root.right = new Node(3);
        t.root.left.left = new Node(4);
        t.root.left.right = new Node(5);
        t.root.right.left = new Node(6);
        t.root.right.right = new Node(7);

        t.count();
    }
}
