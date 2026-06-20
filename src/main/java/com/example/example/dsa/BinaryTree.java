package com.example.example.dsa;

import javax.swing.tree.TreeNode;

class Node
{
    int data;
    Node left,right;

    Node(int data)
    {
        this.data=data;
        left=null;
        right=null;
    }
}
class Tree {
        Node root;
        void insert(int val)
        {
            root = insertRec(root, val);
        }
    private Node insertRec(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.data) node.left = insertRec(node.left, value);
        else node.right = insertRec(node.right, value);
        return node;
    }

    // Inorder Traversal
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }
}
public class BinaryTree {

    public static void main(String args[])
    {
        Tree tree = new Tree();

        tree.insert(10);
        tree.insert(5);
        tree.insert(20);
        tree.insert(15);

        System.out.print("Inorder Traversal: ");
        tree.inorder(tree.root);  // Output should be:

    }
}
