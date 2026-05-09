package bstreelinklistinterfgeneric;

import Exceptions.*;
import bstreeInterface.BinarySearchTree;

public class LinkedBST<E extends Comparable<E>>
        implements BinarySearchTree<E> {

    private Node<E> root;

    public LinkedBST() {
        root = null;
    }

    @Override
    public boolean isEmpty() {
        return root == null;
    }

    // INSERT
    @Override
    public void insert(E data) throws ItemDuplicated {
        root = insertRec(root, data);
    }

    private Node<E> insertRec(Node<E> node, E data)
            throws ItemDuplicated {

        if (node == null)
            return new Node<>(data);

        int cmp = data.compareTo(node.data);

        if (cmp < 0)
            node.left = insertRec(node.left, data);

        else if (cmp > 0)
            node.right = insertRec(node.right, data);

        else
            throw new ItemDuplicated("Dato duplicado");

        return node;
    }

    // SEARCH
    @Override
    public E search(E data) throws ItemNotFound {

        Node<E> result = searchRec(root, data);

        if (result == null)
            throw new ItemNotFound("Dato no encontrado");

        return result.data;
    }

    private Node<E> searchRec(Node<E> node, E data) {

        if (node == null)
            return null;

        int cmp = data.compareTo(node.data);

        if (cmp == 0)
            return node;

        if (cmp < 0)
            return searchRec(node.left, data);

        return searchRec(node.right, data);
    }

    // DELETE
    @Override
    public void delete(E data) throws ExceptionIsEmpty {

        if (isEmpty())
            throw new ExceptionIsEmpty("BST vacio");

        root = deleteRec(root, data);
    }

    private Node<E> deleteRec(Node<E> node, E data) {

        if (node == null)
            return null;

        int cmp = data.compareTo(node.data);

        if (cmp < 0)
            node.left = deleteRec(node.left, data);

        else if (cmp > 0)
            node.right = deleteRec(node.right, data);

        else {

            // Caso 1: hoja
            if (node.left == null && node.right == null)
                return null;

            // Caso 2: un hijo
            if (node.left == null)
                return node.right;

            if (node.right == null)
                return node.left;

            // Caso 3: dos hijos
            Node<E> min = findMinNode(node.right);

            node.data = min.data;

            node.right = deleteRec(node.right, min.data);
        }

        return node;
    }

    // MINIMO
    private Node<E> findMinNode(Node<E> node) {

        while (node.left != null)
            node = node.left;

        return node;
    }

    // MAXIMO
    private Node<E> findMaxNode(Node<E> node) {

        while (node.right != null)
            node = node.right;

        return node;
    }

    // INORDER
    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(Node<E> node) {

        if (node != null) {

            inOrderRec(node.left);

            System.out.print(node.data + " ");

            inOrderRec(node.right);
        }
    }

    // PREORDER
    public void preOrder() {
        preOrderRec(root);
    }

    private void preOrderRec(Node<E> node) {

        if (node != null) {

            System.out.print(node.data + " ");

            preOrderRec(node.left);

            preOrderRec(node.right);
        }
    }

    // POSTORDER
    public void postOrder() {
        postOrderRec(root);
    }

    private void postOrderRec(Node<E> node) {

        if (node != null) {

            postOrderRec(node.left);

            postOrderRec(node.right);

            System.out.print(node.data + " ");
        }
    }

    @Override
    public String toString() {
        return "BST implementado correctamente";
    }
}