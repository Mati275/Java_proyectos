package java.domain.model;

import java.domain.exeptions.ElementInListException;
import java.domain.exeptions.ElementNoFoundException;

/**
 * A class that sorts and group elements in a list, the elements are sorted in ascending order
 * @param <T>
 */
public class MyListHeaderOrdered <T extends Identifiable & Comparable<T>> implements IList<T> {

    // ATTRIBUTES
    private Node<T> firstNode;

    // CONSTRUCTOR
    public MyListHeaderOrdered( T[] elements ) throws ElementInListException {

        firstNode = new Node<>(null); // Creating a void node to be the header

        for( int i = 0; i < elements.length; i++ ){

            add(elements[i]);

        }

    }


    // *************
    // OTHER METHODS
    // *************

    @Override
    public void add(T newData) throws ElementInListException {

        Node<T> aux = firstNode;
        Node<T> newNode;

        while(aux.nextNode != null){

            // If the node that wants to be added is smaller, add it before the next node
            if( newData.compareTo(aux.nextNode.data) < 0 ){

                // Create the node, and keep the reference of "aux.nextNode" just after this node
                newNode = new Node<T>(newData, aux.nextNode);

                aux.nextNode = newNode;

            }

        } // Arrived to the last node --> Is the higher node

        newNode = new Node<>(newData);  // Create the node
        aux.nextNode = newNode;         // Keep the reference on the "next" of the last node

    }
    // INVENTED METHOD -- TO PRACTICE

    public void addRecursive(T newData){

        firstNode.addRecursive(newData);
    }


    @Override
    public void delete(T data) throws ElementNoFoundException {

    }

    @Override
    public T findById(int id) {
        return null;
    }

    @Override
    public boolean containsById(int id) {
        return false;
    }

    @Override
    public boolean exist(T data) {
        return false;
    }

    @Override
    public T[] toArray() {
        return null;
    }

    @Override
    public int listLenght() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public String toString(){

        Node<T> aux = firstNode.nextNode;

        if( aux != null ){
            return toStringRec( aux );
        }
        // The list is empty

        return "";

    }

    private String toStringRec( Node<T> aux ){
        // Base case
        if( aux.nextNode == null ){
            return aux.data.toString() + "\n";
        } // Hasn't arrived to the end

        return toStringRec( aux.nextNode ) + aux.data.toString() + "\n";


    }


    private class Node<E extends Identifiable & Comparable<T>>{

        private E data;
        private Node<E> nextNode;

        public Node( E data, Node<E> nextNode ){
            this.data = data;
            this.nextNode = nextNode;
        }

        public Node( E data ){
            this(data, null);
        }

        // INVENTED METHOD -- TO PRACTICE

        /**
         *
         * @param newData
         */
        private void addRecursive(E newData){

            // Base case
            if( nextNode == null ){
                nextNode = new Node<>(newData);
                return;
            } // Next node is not null

            if( newData.compareTo(nextNode.data) < 0){
                Node<E> newNode = new Node<E>(newData, nextNode);

                nextNode = newNode;
                return;
            }

            nextNode.addRecursive(newData);


        }

    }
}
