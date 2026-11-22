package java.domain.model;


import java.domain.exeptions.ElementInListException;
import java.domain.exeptions.ElementNoFoundException;

/**
 * A list of elements not ordered without a header, the next node of the last is null
 */
public class MyListNoHeader<T extends Identifiable> implements IList<T>{

    private Node<T> firstNode;

    public MyListNoHeader(T[] elements ) throws ElementInListException {

        if(elements != null){
            for(int i = 0; i < elements.length; i++){
                add(elements[i]);
            }
        }

    }

    public MyListNoHeader() throws ElementInListException {
        this(null);
    }

    @Override
    public void add(T newData) throws ElementInListException {

        // Special case for the first one
        if( firstNode == null ){
            firstNode = new Node<T>(newData);
            return;
        }

        Node<T> aux = firstNode;

        // When the node is not the last one
        while (aux.nextNode != null ){

            // If the element is on the list
            if( aux.data.equals(newData) ){
                throw new ElementInListException("The element: " + newData.toString() + " is already on the list");
            }

            aux = aux.nextNode; // Go to the next node
        }
        // aux is the last node


        // Check if the last node is the same as the added data (it won't be checked)
        if( aux.data.equals(newData) ){
            throw new ElementInListException("The element: " + newData.toString() + " is already on the list");
        }

        aux.nextNode = new Node<T>(newData);

    }

    @Override
    public void delete(T data)  throws ElementNoFoundException {
        return;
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
    public T FindById(int id) {
        return null;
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

    /**
     *
     * @return a string with the inversed order of the linked sequence
     */
    @Override
    public String toString(){
        return "";
    }


    private static class Node<T>{

        private T data;
        private Node<T> nextNode;

        public Node( T data, Node<T> nextNode ){
            this.data = data;
            this.nextNode = nextNode;
        }

        public Node( T data ){
            this(data, null);
        }

    }


}
