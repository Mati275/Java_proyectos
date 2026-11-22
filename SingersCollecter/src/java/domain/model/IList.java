package java.domain.model;

import java.domain.exeptions.ElementInListException;
import java.domain.exeptions.ElementNoFoundException;

/**
 * This interface crates a linked list with/without a header, and requires that the type of object T to have an ID (the same as the hashcode)
 * @param <T>
 */

public interface IList<T extends Identifiable> {

    /**
     * Add a new node in the list (it cannot be duplicated)
     * @param newData the node added
     * @throws ElementInListException if the element is already on the list
     */
    void add( T newData ) throws ElementInListException;

    /**
     * Delete the data passed by param if is on the list
     * @param data the data that needs to be deleted
     * @throws ElementNoFoundException if the element is not on the list
     */
    void delete( T data ) throws ElementNoFoundException;

    /**
     * Finds the element of the list by their id
     * @param id
     * @return
     */
    T findById( int id );

    /**
     *
     * @param id
     * @return if there is an element with that id
     */
    boolean containsById(int id);


    /**
     *
     * @param data
     * @return if the data is inside the list
     */
    boolean exist( T data );

    /**
     *
     * @return the list transformed to an array
     */
    T[] toArray();

    /**
     *
     * @return the number of elements
     */
    int listLenght();

    /**
     *
     * @return
     */
    boolean isEmpty();



}
