package bstreelinklistinterfgeneric;

import bstreeInterface.BinarySearchTree;
import exceptions.ExceptionIsEmpty;
import exceptions.ItemDuplicated;
import exceptions.ItemNotFound;

public class LinkedBST<E extends Comparable<E>>implements BinarySearchTree<E> {
    class Node {
        public E data;
        public Node left, right;

        public Node(E data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    private Node root;

    public LinkedBST() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    //insert
    public void insert(E data) throws ItemDuplicated {
        root = insertRec(root, data);
    }

    private Node insertRec(Node node, E data)throws ItemDuplicated {
        if (node == null)
            return new Node(data);

        int cmp = data.compareTo(node.data);

        if (cmp == 0)
            throw new ItemDuplicated("Elemento duplicado: " + data);
        else if (cmp < 0)
            node.left  = insertRec(node.left,  data);
        else
            node.right = insertRec(node.right, data);

        return node;
    }

    //saerch
    public E search(E data) throws ItemNotFound {
        Node result = searchRec(root, data);
        if (result == null)
            throw new ItemNotFound(
                    "No encontrado: " + data);
        return result.data;
    }

    private Node searchRec(Node node, E data) {
        if (node == null) return null;

        int cmp = data.compareTo(node.data);

        if      (cmp == 0) return node;
        else if (cmp <  0) return searchRec(node.left,  data);
        else               return searchRec(node.right, data);
    }

    //delete
    public void delete(E data) throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty("Arbol vacioo");
        root = deleteRec(root, data);
    }

    private Node deleteRec(Node node, E data) {
        if (node == null) return null;

        int cmp = data.compareTo(node.data);

        if      (cmp < 0)
            node.left  = deleteRec(node.left,  data);
        else if (cmp > 0)
            node.right = deleteRec(node.right, data);
        else {
            if (node.left  == null) return node.right;
            if (node.right == null) return node.left;

            Node succ  = findMin(node.right);
            node.data  = succ.data;
            node.right = deleteRec(node.right, succ.data);
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    //tostrin
    public String toString() {
        if (isEmpty())
            return "[ Árbol vacío ]";
        StringBuilder sb = new StringBuilder();
        toStringRec(root, sb, "", "Raiz: ");
        return sb.toString();
    }

    private void toStringRec(Node node, StringBuilder sb,
                             String indent, String prefix) {
        if (node == null) return;

        sb.append(indent).append(prefix)
                .append(node.data).append("\n");

        if (node.left != null || node.right != null) {
            toStringRec(node.left,  sb,
                    indent + "   ", "├─ izq: ");
            toStringRec(node.right, sb,
                    indent + "   ", "└─ der: ");
        }
    }

    //7
    public String inOrder() {
        StringBuilder sb = new StringBuilder();
        sb.append("InOrden: [ ");
        inOrderRec(root, sb);
        sb.append("]");
        return sb.toString();
    }

    private void inOrderRec(Node node, StringBuilder sb) {
        if (node == null) return;
        inOrderRec(node.left, sb);
        sb.append(node.data).append(" ");
        inOrderRec(node.right, sb);
    }
    //8
    public String preOrder() {
        StringBuilder sb = new StringBuilder();
        sb.append("PreOrden: [ ");
        preOrderRec(root, sb);
        sb.append("]");
        return sb.toString();
    }

    private void preOrderRec(Node node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.data).append(" ");
        preOrderRec(node.left, sb);
        preOrderRec(node.right, sb);
    }

    //9
    public String postOrder() {
        StringBuilder sb = new StringBuilder();
        sb.append("PostOrden: [ ");
        postOrderRec(root, sb);
        sb.append("]");
        return sb.toString();
    }

    private void postOrderRec(Node node, StringBuilder sb) {
        if (node == null) return;
        postOrderRec(node.left, sb);
        postOrderRec(node.right, sb);
        sb.append(node.data).append(" ");
    }

    //10
    public E findMinNode() throws ItemNotFound {
        if (isEmpty())
            throw new ItemNotFound("Arbol vacío");
        Node curr = root;
        while (curr.left != null)
            curr = curr.left;
        return curr.data;
    }

    public E findMaxNode() throws ItemNotFound {
        if (isEmpty())
            throw new ItemNotFound("arbol vacio");
        Node curr = root;
        while (curr.right != null)
            curr = curr.right;
        return curr.data;
    }

    //2a
    public void destroyNodes() throws ExceptionIsEmpty {
        if (isEmpty())
            throw new ExceptionIsEmpty(
                    "El arbol ya esta vacio");
        root = null;

        System.out.println("Arbol destruido correctamente");
    }

    //2b
    public int countAllNodes() {
        return countAllRec(root);
    }

    private int countAllRec(Node node) {
        if (node == null) return 0;
        return 1 + countAllRec(node.left)
                + countAllRec(node.right);
    }

    //2c
    public int countNodes() {
        return countNodesRec(root);
    }

    private int countNodesRec(Node node) {
        if (node == null) return 0;

        if (node.left == null && node.right == null)
            return 0;
        return 1 + countNodesRec(node.left)
                + countNodesRec(node.right);
    }

    //2d
    public int height(E x) {
        Node target = searchRec(root, x);
        if (target == null) return -1;

        java.util.Queue<Node> queue =
                new java.util.LinkedList<>();
        queue.add(target);
        int h = -1;

        while (!queue.isEmpty()) {
            h++;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Node curr = queue.poll();
                if (curr.left  != null) queue.add(curr.left);
                if (curr.right != null) queue.add(curr.right);
            }
        }
        return h;
    }

    //2e
    public int amplitude() {
        if (isEmpty()) return 0;

        java.util.Queue<Node> queue =
                new java.util.LinkedList<>();
        queue.add(root);
        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            if (size > maxWidth) maxWidth = size;
            for (int i = 0; i < size; i++) {
                Node curr = queue.poll();
                if (curr.left  != null) queue.add(curr.left);
                if (curr.right != null) queue.add(curr.right);
            }
        }
        return maxWidth;
    }

    //3a
    public int areaBST() {
        if (isEmpty()) return 0;

        java.util.Queue<Node> queue=new java.util.LinkedList<>();
        queue.add(root);
        int leaves = 0;
        int h      = -1;

        while (!queue.isEmpty()) {
            h++;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Node curr = queue.poll();
                if (curr.left == null
                        && curr.right == null)
                    leaves++;
                if (curr.left  != null) queue.add(curr.left);
                if (curr.right != null) queue.add(curr.right);
            }
        }
        return leaves * h;
    }
    //3b
    public void drawBST() {

        System.out.println("│   Arbol Binario de Busqueda   │");
        if (isEmpty()) {
            System.out.println("  [ Arbol Vacio ]");
            return;
        }

        System.out.println(toString());
        System.out.println("─────────────────────────────");
        System.out.println("  Nodos totales : "
                + countAllNodes());
        System.out.println("  Hojas         : "
                + (countAllNodes() - countNodes()));
        System.out.println("  Altura        : "
                + height(root.data));
        System.out.println("  Area          : "
                + areaBST());
    }

    //4
    public void parenthesize() {
        parenthesizeRec(root, "");
    }

    private void parenthesizeRec(Node node, String indent) {
        if (node == null) return;

        boolean hasChildren =
                node.left != null || node.right != null;

        if (hasChildren) {
            System.out.println(indent + node.data + " (");
            parenthesizeRec(node.left,
                    indent + "  ");
            parenthesizeRec(node.right,
                    indent + "  ");
            System.out.println(indent + ")");
        } else {
            System.out.println(indent + node.data);
        }
    }

    //4
    public boolean isValidBST() {
        return isValidRec(root, null, null);
    }

    private boolean isValidRec(Node node, E min, E max) {
        if (node == null) return true;

        if (min != null
                && node.data.compareTo(min) <= 0)
            return false;

        if (max != null
                && node.data.compareTo(max) >= 0)
            return false;

        return isValidRec(node.left,  min,       node.data)
                && isValidRec(node.right, node.data, max);
    }


    //5b
    public java.util.List<E> searchRange(E min, E max) {
        java.util.List<E> result =
                new java.util.ArrayList<>();
        searchRangeRec(root, min, max, result);
        return result;
    }

    private void searchRangeRec(Node node,
                                E min, E max,
                                java.util.List<E> result) {
        if (node == null) return;

        if (node.data.compareTo(min) > 0)
            searchRangeRec(node.left, min, max, result);

        if (node.data.compareTo(min) >= 0
                && node.data.compareTo(max) <= 0)
            result.add(node.data);

        if (node.data.compareTo(max) < 0)
            searchRangeRec(node.right, min, max, result);
    }

    //5c
    public int countLeaves() {
        return countLeavesRec(root);
    }

    private int countLeavesRec(Node node) {
        if (node == null) return 0;
        if (node.left == null
                && node.right == null)
            return 1;
        return countLeavesRec(node.left)+countLeavesRec(node.right);
    }

    //5d
    public String printDescending() {
        StringBuilder sb = new StringBuilder();
        sb.append("Descendente: [ ");
        descendingRec(root, sb);
        sb.append("]");
        return sb.toString();
    }

    private void descendingRec(Node node,StringBuilder sb) {
        if (node == null) return;
        descendingRec(node.right, sb);
        sb.append(node.data).append(" ");
        descendingRec(node.left, sb);
    }

}


