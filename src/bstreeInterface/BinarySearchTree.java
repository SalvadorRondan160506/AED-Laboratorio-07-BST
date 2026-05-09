package bstreeInterface;

import Exceptions.*;

public interface BinarySearchTree<E extends Comparable<E>> {

    void insert(E data) throws ItemDuplicated;

    E search(E data) throws ItemNotFound;

    void delete(E data) throws ExceptionIsEmpty;

    boolean isEmpty();
}