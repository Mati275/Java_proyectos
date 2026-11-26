package com.the_raptor_2755.structures;


import com.the_raptor_2755.model.Identifiable;

import java.lang.reflect.Array;

/**
 * Class  that defines a sequence of objects
 * <p>
 * The structure is composed by nodes, without header that each node knows the next node, the "inf" of the nodes cannot be null
 * <p>
 * Specifications:<p>
 * - The list is ordered in ascending order.<p>
 * - The elements cannot be repeated <p>
 * - The list is without header.<p>
 * - All the elements in the list are identifiable --> Are identified by an ID, but ordered as the class says <p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public class LinkedListNoHeader<T extends Identifiable<T>> implements IList<T>{

    // ATTRIBUTES
    private Node firstNode;
    private int size; // The size of the list, it must be updated

    // CONSTRUCTORS

    /**
     * Creates the Linked list with the element passed by param in the array
     * @param elements an array of elements, all the positions must be filled
     * @throws IllegalArgumentException if at least one of the elements is null or two of the elements are the same by their "equals()"
     */
    public LinkedListNoHeader( T[] elements ){

        // If there is an array of elements
        if( elements != null ){

            for(int i = 0; i < elements.length; i++){
                add(elements[i]);
            }

        }

        // There isn't an array of elements
        else{
            this.firstNode = null;
            this.size = 0;
        }

    }

    /**
     * Creates a list with one element
     * @param element the element that is added into the list - CANNOT BE NULL
     */
    public LinkedListNoHeader(T element){
        this( (T[]) new Object[]{element} );
    }

    /**
     * Creates an empty list
     */
    public LinkedListNoHeader(){
        this((T[]) null);
    }


    // GETTERS - SETTERS

    public int getSize() {
        return size;
    }


    // **************
    // OTHER METHODS
    // **************


    @Override
    public void add(T element) {

        // The element that is wanted to add is null
        if(element == null){
            throw new RuntimeException("You are trying to add a null element into the list");
        }

        Node aux = firstNode;
        int cmp;

        // The list is empty
        if( firstNode == null ){
            firstNode = new Node(element);
            size ++;
            return; // end here the method
        }

        // SPECIAL CASE FOR THE FIRST NODE

        cmp = firstNode.inf.compareTo(element);

        // The element passed by param is the first element
        if( firstNode.inf.equals(element) ){
            throw new IllegalArgumentException("The element passed by param " + element.toString() + " is already on the list");
        }

        // The element needs to be on the first place
        else if (cmp > 0){
            firstNode = new Node(element, firstNode);
            size ++;
            return;
        }

        while( aux.next != null ){

            cmp = aux.next.inf.compareTo(element);

            if(cmp == 0){
                throw new IllegalArgumentException("The element passed by param " + element.toString() + " is already on the list");
            }

            else if(cmp > 0){
                aux.next = new Node(element, aux.next);
                size ++;
                return;
            }


            aux = aux.next;
        } // The node needs to be on the last position

        aux.next = new Node(element);
        size ++;

    }

    @Override
    public void delete(T element) {

        // The element that is wanted to delete is null
        if(element == null){
            throw new RuntimeException("You are trying to delete a null element into the list");
        }

        Node aux = firstNode;

        // The list is void
        if( firstNode == null ){
            throw new IllegalArgumentException("The element is not on the list");
        }

        // SPECIAL CASE FOR THE FIRST NODE

        if( firstNode.inf.equals(element) ){
            firstNode = firstNode.next;
            size --;
            return;
        }

        while( aux.next != null ){

            // The element is found
            if( firstNode.inf.equals(element)  ){
                aux.next = aux.next.next;
                size --;
                return;
            }

            aux = aux.next;

        } // The element is not on the list

        throw new IllegalArgumentException("The element is not on the list");

    }

    @Override
    public T[] toArray( T[] array ) {

        // Pass an array by param, because in java, it cannot be created an array of a generic variable inside a public method

        // If the array passed in param, its size is smaller
        if (array.length < size) {
            array = (T[]) Array.newInstance(array.getClass().getComponentType(), size); // Create
        }

        Node aux = firstNode;

        int count = 0;

        // Only one condition, both mean the same
        while(aux != null && count < array.length){

            array[count] = aux.inf;

            count ++;
            aux = aux.next;
        }

        return array;



    }

    // UNNECESSARY
    @Override
    public boolean isOnList(T element) {
        return false;
    }

    @Override
    public boolean isVoid() {
        return firstNode == null;
    }

    @Override
    public T getByPos(int pos) {

        if( pos < 1 ){
            throw new IllegalArgumentException("You are trying to reach a negative position or the 0 element on the list: " + pos);
        }

        if(pos > size){
            return null;
        }

        Node aux = firstNode;
        int count = 1;

        while ( aux != null ){

            if( count == pos ){
                return aux.inf;
            }


            count ++;
            aux = aux.next;
        }

        // NEVER ARRIVES
        return null;



    }


    @Override
    public ITreeOrdered<T> toOrderedTree() {
        return null;
    }



    @Override
    public String toString(){
        Node aux = firstNode;
        String msg = "";
        int count = 1;

        while( aux != null ){

            msg += count + ". " +  aux.inf.toString() + "\n";

            aux = aux.next;
            count++;
        }

        return msg;
    }



    private class Node{

        private T inf;
        private Node next;

        public Node( T inf, Node next ){

            if( inf != null ){
                this.inf = inf;
            }
            else{
                throw new RuntimeException("You are adding information in a node in a LinkedList that is null");
            }

            this.next = next;
        }

        public Node(T inf){
            this(inf, null);
        }



    }
}
