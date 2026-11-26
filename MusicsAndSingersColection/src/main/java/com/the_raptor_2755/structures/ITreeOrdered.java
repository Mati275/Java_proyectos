package com.the_raptor_2755.structures;

import com.the_raptor_2755.model.Identifiable;

/**
 * Interface that defines a sequence of objects ordered in tree
 * <p>
 * The structure is composed by nodes, each node knows its left and right, the "inf" of the nodes cannot be null
 * <p>
 * Specifications:<p>
 * - All the elements in the tree are identifiable --> Are identified by an ID, but ordered as the class says <p>
 * - The tree is ordered in ascending ordered (the most left element is the lowest, the most right element is the higher).<p>
 * - The elements cannot be repeated <p>
 * - The tree must have an attribute indicating its size<p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public interface ITreeOrdered<T extends Identifiable<T>> extends ITree<T>{


    /**
     * {@inheritDoc} <p>
     * In this interface, the element must be ordered<p>
     * @throws IllegalArgumentException if the element already exists
     */
    @Override
    void add(T element);

    /**
     * {@inheritDoc} <p>
     * @throws IllegalArgumentException if the element don't exists
     */
    @Override
    void delete(T element);


    /**
     *
     * @return the element on that position, null if the size of the tree is smaller than the "pos" param
     * @param pos the position of the element (ordered) that we want to get
     * @throws IllegalArgumentException if the parameter is <= 0
     */
    T getByPos(int pos);

    /**
     *
     * @return this tree transformed to a list (ordered list)
     */
    IList<T> toList();



}
