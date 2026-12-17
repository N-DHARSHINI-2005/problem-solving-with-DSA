import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeTraversal {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    static class BinaryTree {

        Node root;

        // Insert using Queue
        void insert(int data) {

            Node newNode = new Node(data);

            if (root == null) {
                root = newNode;
                return;
            }

            Queue<Node> q = new LinkedList<>();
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

        // Level Order
        void levelOrder() {

            if (root == null) return;

            Queue<Node> q = new LinkedList<>();
            q.add(root);

            while (!q.isEmpty()) {

                Node temp = q.poll();

                System.out.print(temp.data + " ");

                if (temp.left != null)
                    q.add(temp.left);

                if (temp.right != null)
                    q.add(temp.right);
            }
        }

        // Inorder: Left, Root, Right
        void inorder(Node root) {

            if (root == null) return;

            inorder(root.left);

            System.out.print(root.data + " ");

            inorder(root.right);
        }

        // Preorder: Root, Left, Right
        void preorder(Node root) {

            if (root == null) return;

            System.out.print(root.data + " ");

            preorder(root.left);

            preorder(root.right);
        }

        // Postorder: Left, Right, Root
        void postorder(Node root) {

            if (root == null) return;

            postorder(root.left);

            postorder(root.right);

            System.out.print(root.data + " ");
        }
    }

    public static void main(String[] args) {

        BinaryTree t = new BinaryTree();

        t.insert(1);
        t.insert(2);
        t.insert(3);
        t.insert(4);
        t.insert(5);
        t.insert(6);
        t.insert(7);

        System.out.println("Level Order:");
        t.levelOrder();

        System.out.println("\nInorder:");
        t.inorder(t.root);

        System.out.println("\nPreorder:");
        t.preorder(t.root);

        System.out.println("\nPostorder:");
        t.postorder(t.root);
    }
}

