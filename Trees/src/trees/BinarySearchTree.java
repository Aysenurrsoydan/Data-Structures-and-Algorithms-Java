package trees;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree<Type extends Comparable<? super Type>> {
    private BinaryNode<Type> root;
    private int count;

    public BinarySearchTree() {
        root = null;
        count = 0;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // Public search method
    public boolean contains(Type x) {
        return contains(x, root);
    }

    // Recursive helper for search: O(height)
    private boolean contains(Type x, BinaryNode<Type> n) {
        if (n == null) {
            return false;
        }
        int cmp = x.compareTo(n.data);
        if (cmp < 0) {
            return contains(x, n.left);
        }
        if (cmp > 0) {
            return contains(x, n.right);
        }
        return true;
    }

    // Finds the smallest key in the BST
    public Type findMin() {
        BinaryNode<Type> minNode = findMin(root);
        return (minNode == null) ? null : minNode.data;
    }

    private BinaryNode<Type> findMin(BinaryNode<Type> n) {
        if (n == null) {
            return null;
        }
        if (n.left == null) {
            return n;
        }
        return findMin(n.left);
    }

    // Finds the largest key in the BST
    public Type findMax() {
        BinaryNode<Type> maxNode = findMax(root);
        return (maxNode == null) ? null : maxNode.data;
    }

    private BinaryNode<Type> findMax(BinaryNode<Type> n) {
        if (n == null) {
            return null;
        }
        while (n.right != null) {
            n = n.right;
        }
        return n;
    }

    // Public insert method
    public void insert(Type x) {
        root = insert(x, root);
    }

    // Recursive helper for insertion (ignores duplicates)
    private BinaryNode<Type> insert(Type x, BinaryNode<Type> n) {
        if (n == null) {
            count++;
            return new BinaryNode<>(x);
        }
        int cmp = x.compareTo(n.data);
        if (cmp < 0) {
            n.left = insert(x, n.left);
        } else if (cmp > 0) {
            n.right = insert(x, n.right);
        }
        return n;
    }

    // Public remove method
    public void remove(Type x) {
        root = remove(x, root);
    }

    // Recursive helper handling 3 cases: leaf, one child, two children
    private BinaryNode<Type> remove(Type x, BinaryNode<Type> n) {
        if (n == null) {
            return null;
        }
        int cmp = x.compareTo(n.data);
        if (cmp < 0) {
            n.left = remove(x, n.left);
        } else if (cmp > 0) {
            n.right = remove(x, n.right);
        } else if (n.left != null && n.right != null) {
            // Case 3: Two children -> replace with inorder successor
            n.data = findMin(n.right).data;
            n.right = remove(n.data, n.right);
        } else {
            // Case 1 & 2: Leaf or one child
            count--;
            n = (n.left != null) ? n.left : n.right;
        }
        return n;
    }

    // Returns all elements in sorted (inorder) sequence
    public List<Type> inorder() {
        List<Type> result = new ArrayList<>();
        BinaryTree.inorder(root, result);
        return result;
    }

    // Validates whether the tree satisfies the global BST property
    public boolean isBST() {
        return isBST(root, null, null);
    }

    private boolean isBST(BinaryNode<Type> t, Type lo, Type hi) {
        if (t == null) {
            return true;
        }
        if (lo != null && t.data.compareTo(lo) <= 0) {
            return false;
        }
        if (hi != null && t.data.compareTo(hi) >= 0) {
            return false;
        }
        return isBST(t.left, lo, t.data) && isBST(t.right, t.data, hi);
    }

    // Builds a minimum-height balanced BST from a sorted list
    public static <Type extends Comparable<? super Type>> BinarySearchTree<Type> fromSorted(List<Type> sortedList) {
        BinarySearchTree<Type> bst = new BinarySearchTree<>();
        bst.root = build(sortedList, 0, sortedList.size() - 1);
        bst.count = sortedList.size();
        return bst;
    }

    private static <Type> BinaryNode<Type> build(List<Type> a, int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        int mid = (lo + hi) / 2;
        BinaryNode<Type> n = new BinaryNode<>(a.get(mid));
        n.left = build(a, lo, mid - 1);
        n.right = build(a, mid + 1, hi);
        return n;
    }
}