package bstreelinklistinterfgeneric;

import exceptions.*;

public class Prueba {

    public static void main(String[] args) {

        LinkedBST<Integer> bst = new LinkedBST<>();


        // INSERCIOn


        System.out.println("=== INSERCION ===");

        int[] valores = {15, 8, 22, 5, 12, 18, 30};

        try {

            for (int v : valores) {
                bst.insert(v);
            }

            System.out.println("Insertados: 15 8 22 5 12 18 30");

        } catch (ItemDuplicated e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }


        // TOSTRING

        System.out.println("\n=== ESTRUCTURA DEL ARBOL ===");

        System.out.println(bst.toString());


        // BUSQUEDA
        System.out.println("=== BUSQUEDA ===");

        try {

            System.out.println(
                    "- Buscar 12: " + bst.search(12));

            System.out.println(
                    "- Buscar 21: " + bst.search(21));

        } catch (ItemNotFound e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }


        // RECORRIDOS
        System.out.println("\n=== RECORRIDOS ===");

        System.out.println(bst.inOrder());

        System.out.println(bst.preOrder());

        System.out.println(bst.postOrder());


        // MÍNIMO Y MÁXIMO

        System.out.println("\n=== MINIMO Y MAXIMO ===");

        try {

            System.out.println(
                    "Minimo: " + bst.findMinNode());

            System.out.println(
                    "Maximo: " + bst.findMaxNode());

        } catch (ItemNotFound e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }

        // ELIMINACIÓN
        System.out.println("\n=== ELIMINACION ===");

        try {

            bst.delete(5);

            System.out.println(
                    "Eliminado 5 (hoja):");

            System.out.println(bst.inOrder());


            bst.delete(30);

            bst.delete(22);

            System.out.println(
                    "Eliminado 22 (un hijo):");

            System.out.println(bst.inOrder());


            bst.delete(8);

            System.out.println(
                    "Eliminado 8 (dos hijos):");

            System.out.println(bst.inOrder());

        } catch (ExceptionIsEmpty e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }

        // DUPLICADOS
        System.out.println("\n=== PRUEBA DUPLICADO ===");

        try {

            bst.insert(15);

        } catch (ItemDuplicated e) {

            System.out.println(
                    "Correcto — " + e.getMessage());
        }

        // NUEVO BST
        LinkedBST<Integer> bst2 =
                new LinkedBST<>();

        try {

            for (int v :
                    new int[]{15,8,22,5,12,18,30}) {

                bst2.insert(v);
            }

        } catch (ItemDuplicated e) {

            System.out.println(e.getMessage());
        }


        // EJERCICIO 02
        System.out.println("\n=== EJERCICIO 02 ===");

        System.out.println("countAllNodes : "+ bst2.countAllNodes());

        System.out.println("countNodes    : "+ bst2.countNodes());

        System.out.println("height(15)    : "+ bst2.height(15));

        System.out.println( "height(8)     : " + bst2.height(8));

        System.out.println( "height(99)    : "+ bst2.height(99));

        System.out.println("amplitude     : "+ bst2.amplitude());

        // EJERCICIO 03

        System.out.println("\n=== EJERCICIO 03 ===");

        System.out.println("areaBST: " + bst2.areaBST());

        bst2.drawBST();

        LinkedBST<Integer> bstB =new LinkedBST<>();

        try {

            for (int v :new int[]{10,5,15,3,7,12,20}) {

                bstB.insert(v);
            }

        } catch (ItemDuplicated e) {

            System.out.println(e.getMessage());
        }

        System.out.println("¿Misma area?: " + sameArea(bst2, bstB));


        // EJERCICIO 04
        System.out.println("\n=== EJERCICIO 04 ===");

        System.out.println("-- parenthesize --");

        bst2.parenthesize();

        System.out.println("isValidBST: "+ bst2.isValidBST());

        // EJERCICIO 05
        System.out.println( "\n=== INVENTARIO ===");

        LinkedBST<Integer> inv =new LinkedBST<>();

        try {

            for (int c : new int[]{50,30,70,20,40,60,80,10,45}) {
                inv.insert(c);
            }

        } catch (ItemDuplicated e) {
            System.out.println(e.getMessage());
        }

        System.out.println(inv.toString());

        System.out.println("Range [30,60] : "+ inv.searchRange(30, 60));

        System.out.println("countLeaves   : "+ inv.countLeaves());

        System.out.println(inv.printDescending());


        // DESTROY
        System.out.println("\n=== destroyNodes ===");

        try {

            bst2.destroyNodes();

            System.out.println("isEmpty: "+ bst2.isEmpty());

            bst2.destroyNodes();

        } catch (ExceptionIsEmpty e) {

            System.out.println("Correcto → "+ e.getMessage());
        }
    }

    // sameArea
    public static boolean sameArea(
            LinkedBST<Integer> bst1,
            LinkedBST<Integer> bst2) {

        return bst1.areaBST()
                == bst2.areaBST();
    }
}