package trees;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TreeDemo {

    public static void main(String[] args) {
        // --- DAY 1: GENERAL BINARY TREE & TRAVERSALS ---
        BinaryNode<Character> g = new BinaryNode<>('G');
        BinaryNode<Character> d = new BinaryNode<>('D');
        BinaryNode<Character> e = new BinaryNode<>('E', g, null);
        BinaryNode<Character> f = new BinaryNode<>('F');
        BinaryNode<Character> b = new BinaryNode<>('B', d, e);
        BinaryNode<Character> c = new BinaryNode<>('C', null, f);
        BinaryNode<Character> root = new BinaryNode<>('A', b, c);

        List<Character> preList = new ArrayList<>();
        List<Character> inList = new ArrayList<>();
        List<Character> postList = new ArrayList<>();

        BinaryTree.preorder(root, preList);
        BinaryTree.inorder(root, inList);
        BinaryTree.postorder(root, postList);

        System.out.println("=== DAY 1: BINARY TREE ===");
        System.out.println("Preorder  : " + preList);
        System.out.println("Inorder   : " + inList);
        System.out.println("Postorder : " + postList);
        System.out.println("Size      : " + BinaryTree.size(root));
        System.out.println("Height    : " + BinaryTree.height(root));
        System.out.println("Leaves    : " + BinaryTree.countLeaves(root));
        System.out.println("isFull    : " + BinaryTree.isFull(root));

        // --- DAY 2: BINARY SEARCH TREE (BST) ---
        System.out.println("\n=== DAY 2: BINARY SEARCH TREE ===");
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] keys = {50, 40, 60, 30, 45, 70, 42};
        for (int k : keys) {
            bst.insert(k);
        }

        System.out.println("Inorder (Sorted) : " + bst.inorder());
        System.out.println("Contains 42?     : " + bst.contains(42));
        System.out.println("Min / Max        : " + bst.findMin() + " / " + bst.findMax());
        System.out.println("Is valid BST?    : " + bst.isBST());

        // Test remove (Case 3: node 40 has two children)
        bst.remove(40);
        System.out.println("After remove(40) : " + bst.inorder());

        // --- DAY 2: APPLICATIONS (TREESORT & BALANCED BUILD) ---
        System.out.println("\n=== DAY 2: APPLICATIONS ===");
        Integer[] arr = {38, 12, 77, 5, 64, 29, 91, 50};
        TreeApplications.treeSort(arr);
        System.out.println("TreeSort Output  : " + Arrays.toString(arr));

        List<Integer> sortedData = Arrays.asList(10, 20, 30, 40, 50, 60, 70);
        BinarySearchTree<Integer> balancedBst = BinarySearchTree.fromSorted(sortedData);
        System.out.println("Balanced Inorder : " + balancedBst.inorder());
    }
}