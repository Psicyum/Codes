public class BinarySearchTree<T extends Comparable<T>> {
    private class Node {
        T data;
        Node left, right;
        Node(T data) { this.data = data; }
    }

    private Node root;

    public void insert(T data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, T data) {
        if (node == null) return new Node(data);
        if (data.compareTo(node.data) < 0)
            node.left = insertRec(node.left, data);
        else
            node.right = insertRec(node.right, data);
        return node;
    }

    public boolean search(T data) {
        return searchRec(root, data);
    }

    private boolean searchRec(Node node, T data) {
        if (node == null) return false;
        if (data.equals(node.data)) return true;
        if (data.compareTo(node.data) < 0)
            return searchRec(node.left, data);
        else
            return searchRec(node.right, data);
    }

    public void inorderTraversal() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.print(node.data + " ");
            inorderRec(node.right);
        }
    }

    public void remove(T data) {
        root = removeRec(root, data);
    }

    private Node removeRec(Node node, T data) {
        if (node == null) return null;
        if (data.compareTo(node.data) < 0) {
            node.left = removeRec(node.left, data);
        } else if (data.compareTo(node.data) > 0) {
            node.right = removeRec(node.right, data);
        } else {
            // node with only one child or no child
            if (node.left == null) return node.right;
            else if (node.right == null) return node.left;

            // node with two children: get inorder successor
            node.data = minValue(node.right);
            node.right = removeRec(node.right, node.data);
        }
        return node;
    }

    private T minValue(Node node) {
        T minv = node.data;
        while (node.left != null) {
            minv = node.left.data;
            node = node.left;
        }
        return minv;
    }
}
