package com.the_raptor_2755.model;

import com.the_raptor_2755.structures.BinaryTreeComp;

/**
 * Class that uses a {@link BinaryTreeComp} to store singers
 * <p>
 * Specifications:<p>
 * - The singers are ordered in ascending order.<p>
 * - The singers cannot be repeated (two with the same id) <p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public class SingerCollecter {

    // ATTRIBUTES
    private final BinaryTreeComp<Singer> singerCollector;

    // CONSTRUCTORS
    public SingerCollecter( Singer singer ){
        singerCollector = new BinaryTreeComp<>(singer);
    }

    public SingerCollecter(){
        this(null);
    }

    // **************
    // OTHER METHODS
    // **************

    public void add( Singer singer ){
        singerCollector.add(singer);
    }

    public void delete( Singer singer ){
        singerCollector.delete(singer);
    }

    public Singer getByPos(int pos){
        return singerCollector.getByPos(pos);
    }

    public boolean isVoid(){
        try{
            return singerCollector.isVoid();
        } catch (Exception _){

        }
        return false;
    }

    public void removeAllSingers(){
        singerCollector.removeAllElements();
    }

    public int numSingers(){
        return singerCollector.getSize();
    }




}
