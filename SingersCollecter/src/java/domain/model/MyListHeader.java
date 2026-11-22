package java.domain.model;

import java.domain.exeptions.ElementInListException;
import java.domain.exeptions.ElementNoFoundException;

/**
 * A list of elements not ordered with a header, the next node of the last is null
 */
public class MyListHeader<T extends Identifiable> implements IList<T>{

    // NOTE: it's possible to make a private class of a node inside this class instead of a public class

    // ATTRIBUTTES

    private final Node<T> firstNode; // this node is empty



    // CONSTRUCTORS
    public MyListHeader(T[] elements ) throws ElementInListException {

        firstNode = new Node<T>(null);

        if(elements != null){
            for(int i = 0; i < elements.length; i++){
                add(elements[i]);
            }
        }

    }

    public MyListHeader() throws ElementInListException{
        this( null );
    }


    // ************
    // OTHER METHODS
    // ************
    @Override
    public void add(T newData) throws ElementInListException {

        Node<T> newNode;

        if( exist(newData) ){
            throw new ElementInListException("You are adding a node: " + newData + " That already exists on the list");
        }

        newNode = new Node<T>(newData);

        newNode.nextNode = firstNode.nextNode;
        firstNode.nextNode = newNode;
        // They are added in the beggining


    }

    @Override
    public void delete(T data) throws ElementNoFoundException {

        Node<T> aux = firstNode;

        while ( aux.nextNode != null ){

            if( aux.nextNode.data.equals(data) ){

                // If aux.nextNode (the node that it's deleted) isn't the last node
                if(aux.nextNode.nextNode != null){
                    aux.nextNode = aux.nextNode.nextNode;
                }
                // The node deleted is the last node
                else {
                    aux.nextNode = null;
                }

            }


            aux = aux.nextNode;

        }
        // Element not found

        throw new ElementNoFoundException("The element: " + data.toString() + " is not in the list");


    }

    @Override
    public T findById(int id) {
        if( firstNode.nextNode != null ){
            return firstNode.nextNode.findByid(id);
        }

        return null;
    }

    @Override
    public boolean containsById(int id) {

        if( firstNode.nextNode != null ){
            return firstNode.nextNode.containsById(id);
        }
        return false;

    }

    @Override
    public boolean exist(T data) {

        Node<T> aux = firstNode;

        // If there is a node in the list (the first one is void)
        if(firstNode.nextNode != null){

            aux = aux.nextNode; // Assign the auxiliar node to the first node

            // When the node is
            while(aux.nextNode != null){


                if( aux.data.equals(data) ){
                    return true;
                }
                aux = aux.nextNode;
            }
        }



        return false;

    }


    @Override
    public T[] toArray() {

        T[] array = (T[]) new Object[ listLenght() ];
        Node<T> aux = firstNode;

        for(int i = 0; aux.nextNode != null && i < array.length; i++){

            array[i] = aux.nextNode.data;

            aux = aux.nextNode;

        }

        return array;
    }

    @Override
    public int listLenght() {

        Node<T> aux = firstNode;
        int count = 0;

        while( aux.nextNode != null ){
            count++;
            aux = aux.nextNode;
        }

        return count;

    }

    @Override
    public boolean isEmpty() {
        return firstNode.nextNode == null;
    }


    private static class Node<F extends Identifiable>{

        private F data;
        private Node<F> nextNode;

        /**
         * Creating the node with a node next
         * @param data the data that this node contains
         * @param nextNode the next node of the sequence
         */
        public Node( F data, Node<F> nextNode ){
            this.data = data;
            this.nextNode = nextNode;
        }


        /**
         * Creating the node without any node next
         * @param data the data that this node contains
         */
        public Node( F data ){
            this( data, null);
        }

        // GETTERS

        public F getData() {
            return data;
        }

        public Node<F> getNextNode() {
            return nextNode;
        }

        // *********
        // OTHER METHODS
        // **********

        private boolean containsById(int id){

            // Base case

            if( data.getId() == id){
                return true;
            }
            // Is not the id

            if( nextNode == null ){
                return false;
            }
            // Is not the last node

            return nextNode.findById(id);


        }


        private F findById(int id){

            // base case
            if( data.getId() == id ) {
                return data;
            }
            // Is not the id

            if( nextNode == null ){
                return null;
            }

            return nextNode.findById(id);


        }

    }
}
