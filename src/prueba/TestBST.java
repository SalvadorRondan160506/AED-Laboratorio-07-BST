package prueba;

import bstreelinklistinterfgeneric.LinkedBST;

public class TestBST {

    public static void main(String[] args) {

        LinkedBST<Integer> bst = new LinkedBST<>();

        try {

            bst.insert(15);
            bst.insert(8);
            bst.insert(22);
            bst.insert(5);
            bst.insert(12);
            bst.insert(18);
            bst.insert(30);

            System.out.println("INORDER:");
            bst.inOrder();

            System.out.println("\nPREORDER:");
            bst.preOrder();

            System.out.println("\nPOSTORDER:");
            bst.postOrder();

            System.out.println("\n\nBuscar 12:");
            System.out.println(bst.search(12));

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}