package trees;

import java.util.List;

public class BinaryTree {

    // Preorder traversal: Root -> Left -> Right
    public static <Type> void preorder(BinaryNode<Type> t, List<Type> out) {
        if (t != null) {
            out.add(t.data);
            preorder(t.left, out);
            preorder(t.right, out);
        }
    }

    // Inorder traversal: Left -> Root -> Right
    public static <Type> void inorder(BinaryNode<Type> t, List<Type> out) {
        if (t != null) {
            inorder(t.left, out);
            out.add(t.data);
            inorder(t.right, out);
        }
    }

    // Postorder traversal: Left -> Right -> Root
    public static <Type> void postorder(BinaryNode<Type> t, List<Type> out) {
        if (t != null) {
            postorder(t.left, out);
            postorder(t.right, out);
            out.add(t.data);
        }
    }

    // Returns the total number of nodes in the tree
    public static <Type> int size(BinaryNode<Type> t) {
        if (t == null) {
            return 0;
        }
        return 1 + size(t.left) + size(t.right);
    }

    // Returns the height of the tree (-1 for an empty tree)
    public static <Type> int height(BinaryNode<Type> t) {
        if (t == null) {
            return -1;
        }
        return 1 + Math.max(height(t.left), height(t.right));
    }

    // Returns the number of leaf nodes in the tree
    public static <Type> int countLeaves(BinaryNode<Type> t) {
        if (t == null) {
            return 0;
        }
        if (t.left == null && t.right == null) {
            return 1;
        }
        return countLeaves(t.left) + countLeaves(t.right);
    }

    // Returns the sum of all integer values in the tree
    public static int sum(BinaryNode<Integer> t) {
        if (t == null) {
            return 0;
        }
        return t.data + sum(t.left) + sum(t.right);
    }

    // Checks whether every node has either 0 or 2 children
    public static <Type> boolean isFull(BinaryNode<Type> t) {
        if (t == null) {
            return true;
        }
        if (t.left == null && t.right == null) {
            return true;
        }
        if (t.left != null && t.right != null) {
            return isFull(t.left) && isFull(t.right);
        }
        return false;
    }
}