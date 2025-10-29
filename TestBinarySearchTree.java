// Program: Binary Search Tree Test
// Author: Kelvin Ng'eno
// Execution Date: October 28, 2025

import java.time.LocalDate;

public class TestBinarySearchTree {
    public static void main(String[] args) {
        // Print name and execution date
        System.out.println("Kelvin Ng'eno : Binary Search Tree Test");
        System.out.println("Execution Date: " + LocalDate.now());
        System.out.println();

        BinarySearchTree<String, Integer> bst = new BinarySearchTree<>();
        String name = "Kelvin ngeno";

        // Insert each letter of the name into the BST with its index
        for (int i = 0; i < name.length(); i++) {
            String letter = name.substring(i, i + 1).toLowerCase();
            bst.put(letter, i);
        }

        // Print the tree horizontally
        System.out.println("Binary Search Tree Output:");
        System.out.println(bst.toStringHT());
    }
}