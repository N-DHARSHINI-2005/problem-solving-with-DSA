class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class BinaryTreeLeafNode {

    Node root;

    void printLeafNodes() {

        java.util.Queue<Node> q = new java.util.LinkedList<>();

        q.add(root);

        while (!q.isEmpty()) {

            Node temp = q.poll();

            if (temp.left == null && temp.right == null) {
                System.out.print(temp.data + " ");
            }

            if (temp.left != null) {
                q.add(temp.left);
            }

            if (temp.right != null) {
                q.add(temp.right);
            }
        }
    }

    public static void main(String[] args) {

        BinaryTreeLeafNode t = new BinaryTreeLeafNode();

        t.root = new Node(1);
        t.root.left = new Node(2);
        t.root.right = new Node(3);
        t.root.left.left = new Node(4);
        t.root.left.right = new Node(5);
        t.root.right.left = new Node(6);
        t.root.right.right = new Node(7);

        System.out.println("Leaf Nodes:");

        t.printLeafNodes();
    }
}
