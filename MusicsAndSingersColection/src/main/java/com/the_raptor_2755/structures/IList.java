package com.the_raptor_2755.structures;

import com.the_raptor_2755.model.Identifiable;

/**
 * Interface that defines a sequence of objects
 * <p>
 * The structure is composed by nodes, without header that each node knows the next node
 * <p>
 * Specifications:<p>
 * - The list is ordered in ascending order.<p>
 * - The elements cannot be repeated <p>
 * - The list is without header.<p>
 * - All the elements in the list are identifiable --> Are ordered and identified by an id <p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public interface IList<T extends Identifiable<T>> {

    /**
     *
     * Adds an element into the list (cannot be already on the list)
     * @param element the element added into the list
     * @throws IllegalArgumentException if the element already exists or the element is null
     */
    void add(T element);

    /**
     *
     * Delete an element into the list
     * @param element the element deleted from
     * @throws IllegalArgumentException if the element is not on the list or the element is null
     */
    void delete(T element);

    /**
     *
     * @param array the array where it's going to be used to store the elements
     * @return the list into an array of the elements (ordered as are in the list)
     */
    T[] toArray( T[] array );


    /**
     *
     * @param element The element that is wanted to know if it's on the list
     * @return true if the element is on the list, false otherwise
     */
    boolean isOnList(T element);


    /**
     *
     * @return true if the list is empty, false otherwise
     */
    boolean isVoid();


    /**
     *
     * @return A string that contains all the elements, one in each line, Ex: "1. " element1.toString() + "\n"
     */
    String toString();


    /**
     *
     * @param pos The position in the list of that element(first, second)
     * @return The Object of that is on the position passed by param, null if is not on the list
     * @throws IllegalArgumentException if the parameter is <= 0
     */
    T getByPos(int pos);


    /**
     *
     *
     * @return the root of the tree (the node that is the root of the tree, is the one of the middle of the list)
     */
    ITreeOrdered<T> toOrderedTree();

}
