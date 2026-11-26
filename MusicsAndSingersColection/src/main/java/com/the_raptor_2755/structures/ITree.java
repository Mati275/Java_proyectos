package com.the_raptor_2755.structures;


/**
 * Interface that defines a sequence of objects not ordered in tree
 * <p>
 * The structure is composed by nodes, each node knows its left and right
 * <p>
 * Specifications:<p>
 * - The tree isn't ordered.<p>
 * - The elements cannot be repeated <p>
 * - The list must have a attribute indicating its size<p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public interface ITree<T> {


    /**
     * Adds an element into the tree (RECURSIVE)
     *
     * @param element the element added into the list
     * @throws IllegalArgumentException if the element already exists or the element is null
     */
    void add(T element);

    /**
     * Delete this element from the list (RECURSIVE)
     * @param element the element deleted
     * @throws IllegalArgumentException if the element don't exist on the list or the element
     */
    void delete(T element);


    /**
     *
     * @return the left subRoot of the root of the tree
     */
    ITree<T> leftChildren();


    /**
     *
     * @return the right subRoot of the root of the tree
     */
    ITree<T> rightChildren();


    /**
     *
     * @return true if it's void the list, false otherwise
     * @throws Exception if the root node is null and the size isn't 0, or the size is 0 and the root node isn't null (failliture of the code)
     */
    boolean isVoid() throws Exception;


    /**
     * Leaves the sequence empty (the "rootNode = null")
     */
    void removeAllElements();


}
