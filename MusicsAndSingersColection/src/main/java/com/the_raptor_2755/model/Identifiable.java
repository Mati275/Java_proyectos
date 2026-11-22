package com.the_raptor_2755.model;


/**
 * Interface that defines that a class is identifiable by an id (int number)
 * <p>
 * Specifications:<p>
 * - The elements are comparable by the id<p>
 * - The elements cannot be repeated <p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public interface Identifiable<T> extends Comparable<T>{

    /**
     *
     * @return the id of this object
     */
    int getId();

}
