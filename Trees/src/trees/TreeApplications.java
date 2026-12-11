package trees;

import java.util.List;

public class TreeApplications {

    // Sorts an array by inserting all elements into a BST and reading inorder
    public static <Type extends Comparable<? super Type>> void treeSort(Type[] a) {
        BinarySearchTree<Type> bst = new BinarySearchTree<>();
        for (Type x : a) {
            bst.insert(x);
        }
        List<Type> sorted = bst.inorder();
        for (int i = 0; i < sorted.size(); i++) {
            a[i] = sorted.get(i);
        }
    }
}