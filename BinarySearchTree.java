// Program: Binary Search Tree Implementation
// Author: Kelvin Ng'eno
// Execution Date: October 28, 2025

import java.util.ArrayList;
import java.util.Iterator;

public class BinarySearchTree<Key extends Comparable<Key>, Value> {

    private class Node {
        private Key key;
        private Value value;
        private Node leftSubtree, rightSubtree;
        private int size;

        public Node(Key key, Value value) {
            this.key = key;
            this.value = value;
            this.size = 1;
        }
    }

    private Node rootNode;

    public BinarySearchTree() {
        rootNode = null;
    }

    private int size(Node node) {
        return node == null ? 0 : node.size;
    }

    public int size() {
        return size(rootNode);
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    private Value get(Node x, Key key) {
        if (x == null) return null;
        int cmp = key.compareTo(x.key);
        if (cmp < 0) return get(x.leftSubtree, key);
        else if (cmp > 0) return get(x.rightSubtree, key);
        else return x.value;
    }

    public boolean contains(Key key) {
        return get(key) != null;
    }

    public Value get(Key key) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        return get(rootNode, key);
    }

    private Node put(Node x, Key key, Value value) {
        if (x == null) return new Node(key, value);
        int cmp = key.compareTo(x.key);
        if (cmp < 0) x.leftSubtree = put(x.leftSubtree, key, value);
        else if (cmp > 0) x.rightSubtree = put(x.rightSubtree, key, value);
        else x.value = value;
        x.size = 1 + size(x.leftSubtree) + size(x.rightSubtree);
        return x;
    }

    public void put(Key key, Value value) {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        if (value == null) {
            delete(key);
            return;
        }
        rootNode = put(rootNode, key, value);
    }

    public void delete(Key key) {
        if (key == null) throw new IllegalArgumentException("Key is null");
        rootNode = delete(rootNode, key);
        assert check();
    }

    private Node delete(Node x, Key key) {
        if (x == null) return null;
        int cmp = key.compareTo(x.key);
        if (cmp < 0) x.leftSubtree = delete(x.leftSubtree, key);
        else if (cmp > 0) x.rightSubtree = delete(x.rightSubtree, key);
        else {
            if (x.leftSubtree == null) return x.rightSubtree;
            if (x.rightSubtree == null) return x.leftSubtree;
            Node t = x;
            x = min(t.rightSubtree);
            x.rightSubtree = deleteMin(t.rightSubtree);
            x.leftSubtree = t.leftSubtree;
        }
        x.size = 1 + size(x.leftSubtree) + size(x.rightSubtree);
        return x;
    }

    public void deleteMin() {
        rootNode = deleteMin(rootNode);
    }

    private Node deleteMin(Node x) {
        if (x.leftSubtree == null) return x.rightSubtree;
        x.leftSubtree = deleteMin(x.leftSubtree);
        x.size = 1 + size(x.leftSubtree) + size(x.rightSubtree);
        return x;
    }

    public void deleteMax() {
        rootNode = deleteMax(rootNode);
    }

    private Node deleteMax(Node x) {
        if (x.rightSubtree == null) return x.leftSubtree;
        x.rightSubtree = deleteMax(x.rightSubtree);
        x.size = 1 + size(x.leftSubtree) + size(x.rightSubtree);
        return x;
    }

    public Key min() {
        return min(rootNode).key;
    }

    private Node min(Node x) {
        if (x.leftSubtree == null) return x;
        return min(x.leftSubtree);
    }

    public Key max() {
        return max(rootNode).key;
    }

    private Node max(Node x) {
        if (x.rightSubtree == null) return x;
        return max(x.rightSubtree);
    }

    private String toStringHT(String prefix, String left, String val, String right, Node x) {
        if (x == null) return "";
        String result = "";
        result += toStringHT(prefix + right, "| ", "+- ", "  ", x.rightSubtree);
        result += prefix + val + x.key + "(" + x.value + ")\n";
        result += toStringHT(prefix + left, "  ", "+- ", "| ", x.leftSubtree);
        return result;
    }

    public String toStringHT() {
        return toStringHT("", "", "", "", rootNode);
    }

    private boolean check() {
        return isBST(rootNode, null, null);
    }

    private boolean isBST(Node x, Key min, Key max) {
        if (x == null) return true;
        if (min != null && x.key.compareTo(min) <= 0) return false;
        if (max != null && x.key.compareTo(max) >= 0) return false;
        return isBST(x.leftSubtree, min, x.key) && isBST(x.rightSubtree, x.key, max);
    }

    public Iterable<Key> keys() {
        ArrayList<Key> result = new ArrayList<>();
        inorder(rootNode, result);
        return result;
    }

    private void inorder(Node x, ArrayList<Key> result) {
        if (x == null) return;
        inorder(x.leftSubtree, result);
        result.add(x.key);
        inorder(x.rightSubtree, result);
    }

    public Iterator<Key> iterator() {
        return keys().iterator();
    }
}