package trees;

public class BinaryNode<Type> {
    Type data;
    BinaryNode<Type> left;
    BinaryNode<Type> right;

    public BinaryNode(Type data) {
        this(data, null, null);
    }

    public BinaryNode(Type data, BinaryNode<Type> left, BinaryNode<Type> right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}