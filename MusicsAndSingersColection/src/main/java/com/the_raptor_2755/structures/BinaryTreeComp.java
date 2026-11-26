package com.the_raptor_2755.structures;

import com.the_raptor_2755.model.Identifiable;

/**
 * Class that defines a sequence of objects ordered in tree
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
public class BinaryTreeComp <T extends Identifiable<T>> implements ITreeOrdered<T>{

    // ATTRIBUTES
    private Node root;
    private int size;

    // CONSTRUCTORS
    public BinaryTreeComp(T element){

        if(element != null){
            this.root = new Node(element);
            this.size = 1;
        }

        else{
            this.root = null;
            this.size = 0;
        }


    }

    public BinaryTreeComp(){
        this(null);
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

        if( element == null ){
            throw new RuntimeException("You are trying to add a null element into the tree");
        }

        root = addRecursive(root, element);

    }

    @Override
    public void delete(T element) {

        if( element == null ){
            throw new RuntimeException("You are trying to delete a null element from the tree");
        }

        root = deleteRecursive( root, element );

    }

    @Override
    public ITree<T> leftChildren() {
        if( root.left == null )
            return null;

        BinaryTreeComp<T> leftTree = new BinaryTreeComp<>();

        leftTree.root = root.left;
        leftTree.size = leftTree.countNodes();

        return leftTree;
    }


    @Override
    public ITree<T> rightChildren() {
        if( root.right == null )
            return null;

        BinaryTreeComp<T> rightTree = new BinaryTreeComp<>();
        rightTree.root = root.right;
        rightTree.size = rightTree.countNodes();

        return rightTree;
    }

    @Override
    public boolean isVoid() throws Exception{

        if(root == null && size == 0){
            return true;
        }
        else if(root != null && size > 0){
            return false;
        }

        throw new Exception("The size is not synchronized with the nodes");


    }

    @Override
    public void removeAllElements() {

        // Restart the tree
        root = null;
        size = 0;

    }

    @Override
    public T getByPos(int pos) {

        // 1. Start from the smallest node, and go on until arriving to the node in the position of order that is on param
        // Inordre: Left, node, Right

        if( pos <= 0 ){
            throw new IllegalArgumentException("You are trying to reach a negative position or the 0 element on the tree: " + pos);
        }

        if( pos > size ){
            return null;
        }

        return getByPositionRecursive( root, pos, new int[]{0} );


    }

    @Override
    public IList<T> toList() {
        return null;
    }


    @Override
    public String toString(){

        return toStringRec(root, new int[]{0});

    }

    /**
     * Only use this method to count nodes when adding a new left or right subtree
     * @return the number of nodes that this tree has
     */
    private int countNodes(){

        if( root != null ){
            return countNodesRecursive(root);
        }

        return 0;


    }





    /**
     *
     * @param node
     * @param element
     * @return
     */
    private Node addRecursive(Node node, T element){

        // Info: Searching until the node that we have in param is null, then add it

        if( node == null ){
            node = new Node(element);
            size ++;
            return node;
        }

        int cmp = element.compareTo(node.inf);

        // The node is the same
        if( cmp == 0 ){
            throw new RuntimeException("You are trying to add two elements that are the same: " + element);
        }

        // The element is smaller --> Check left
        if(cmp < 0){
            node.left = addRecursive(node.left, element);
        }


        // The element is bigger --> Check right
        else{
            node.right = addRecursive(node.right, element);
        }

        return node;

    }

    private Node deleteRecursive(Node node, T element){

        // The element is not on the list ()
        if( node == null ){
            throw new IllegalArgumentException("The node that is wanted to be eliminated is not on the tree: " + element);
        } // The element might be on the list

        int cmp = element.compareTo(node.inf);

        // Is on the right
        if( cmp > 0 ){
            node.right = deleteRecursive(node.right, element);
            return node;
        }

        // Is on the left
        else if(cmp < 0){
            node.left = deleteRecursive(node.left, element);
            return node;
        }

        // Is the element (base case)
        else{
            size --;

            // Is a leaf (hasn't any child)
            if(node.left == null && node.right == null){
                return null;
            }

            // Has 2 children
            else if(node.left != null && node.right != null){

                node.inf = getLowestInfRecursive(node.right); // Change the inf of this node by the one which is the lowest node, starting from the right sub-treeç
                node = deleteLowestRecursive(node);

                return node;

            }

            // Has children from the left
            else if(node.left != null){
                return node.left;
            }

            // Has children from the right
            else {
                return node.right;
            }


        }

    }


    /**
     *
     * @return the lowest "Inf" of the node from the node (root) passed by param
     */
    private T getLowestInfRecursive(Node node){

        // Has no left node --> the lowest node is itself
        if( node.left == null ){
            return node.inf;
        } // Has left node

        return getLowestInfRecursive(node.left);
    }

    /**
     * Delete the lowest node from the sub-tree of the node passed by param
     * @param node
     * @return the node that has to be substituted, if the "node" param is the lowest, the return will be different, otherwise, it will be the same as the node passed in param
     */
    private Node deleteLowestRecursive(Node node){

        // Has no left node --> the lowest node is itself
        if(node.left == null){
            return node.right;
        } // Has left node

        node.left = deleteLowestRecursive(node.left); // The left node might be the last, so put in the left, the content that it had before or the content that have the next left node in the right
        return node; // Is not the last node, so the left node of the parent should be the same


        // A terminos sencillos: Al hacer node.left = deleteLowestRecursive(node.left); El metodo puede devolver o el mismo nodo que hay en parametros, o el nodo de la derecha que hay en parametros

    }


    /**
     *
     * @param node NEVER is null
     * @return the number of nodes that this node has counting itself and all the right sub-tree and left sub-tree
     */
    private int countNodesRecursive(Node node){

        int count = 1;

        if( node.left != null){
            count += countNodesRecursive(node.left);
        }

        if (node.right != null){
            count += countNodesRecursive(node.right);
        }


        return count;

    }


    /**
     *
     * @param node
     * @param pos is always between the values of the size
     * @param count an array of one position always of a value of 0, increments when arriving to the lowest node that isn't counted
     * @return the node that is in the position of the "pos" param in the tree
     */
    private T getByPositionRecursive(Node node, int pos, int[] count){

        // A research in preorder, if all the nodes from the left + the node of the param are the same as "pos", is the node that we're searching

        T inf;

        // Out of bounds case, in theory, impossible to reach
        if( count[0] > pos ){
            return null;
        }

        // Left node
        if( node.left != null ){
            inf = getByPositionRecursive( node.left, pos, count );

            if( inf != null ){
                return inf;
            } // inf is null

        }

        // "This" node (after checking left side)
        count[0] ++;

        // The node we're searching is the node
        if( count[0] == pos ){
            return node.inf;
        }

        // Right node
        if( node.right != null ){

            inf = getByPositionRecursive( node.right, pos, count );

            if(inf != null){
                return inf;
            }


        }

        // Isn't on the left side, right side and isn't this node the one that is looked for
        return null;


    }

    /**
     *
     * @param node
     * @param count an array that always is created with only one position with a "0"
     * @return
     */
    private String toStringRec(Node node, int[] count){
        String msg = "";
        // IN INORDERED

        // We have no node
        if(node == null){
            return msg;
        }

        // Check left
        if( node.left != null ){
            msg += toStringRec(node.left, count);
        }
        count[0] ++;
        // Check itself
        msg += count[0] + ". " + node.inf.toString() + "\n";


        // Check right
        if( node.right != null ){
            msg += toStringRec(node.right, count);
        }

        return msg;
    }



    private class Node{

        private T inf;
        private Node left;
        private Node right;

        public Node( T inf, Node left, Node right ){
            this.inf = inf;
            this.left = left;
            this.right = right;
        }

        public Node( T inf ){
            this(inf, null, null);
        }


        private void addRec(T element){

            int cmp = element.compareTo(inf);

            // The element is the same as this node
            if(cmp == 0){
                throw new RuntimeException("");
            }

            if( cmp < 0 ){

                if( left == null ) {
                    left = new Node(element);
                    return;
                }

                left.addRec(element);
            }

            else{

                if( right == null ){
                    right = new Node(inf);
                    return;
                }
                right.addRec(element);
            }

        }

//        private void eliminateRec(T element){
//
//            int cmp = element.compareTo(inf);
//
//            if( cmp < 0 ){
//
//            }
//
//
//
//        }

    }

}
