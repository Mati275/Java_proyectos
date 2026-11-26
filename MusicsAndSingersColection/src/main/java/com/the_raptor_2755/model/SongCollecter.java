package com.the_raptor_2755.model;

import com.the_raptor_2755.structures.BinaryTreeComp;


/**
 * Class that uses a {@link BinaryTreeComp} to store songs
 * <p>
 * Specifications:<p>
 * - The songs are ordered in ascending order.<p>
 * - The songs cannot be repeated (two with the same id) <p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public class SongCollecter {

    // ATTRIBUTES
    private final BinaryTreeComp<Song> songCollector;

    // CONSTRUCTORS
    public SongCollecter( Song song){
        songCollector = new BinaryTreeComp<>(song);
    }

    public SongCollecter(){
        this(null);
    }

    // **************
    // OTHER METHODS
    // **************

    public void add( Song song){
        songCollector.add(song);
    }

    public void delete( Song song){
        songCollector.delete(song);
    }

    public Song getByPos(int pos){
        return songCollector.getByPos(pos);
    }

    public boolean isVoid(){
        try{
            return songCollector.isVoid();
        } catch (Exception _){

        }
        return false;
    }

    public void removeAllSongs(){
        songCollector.removeAllElements();
    }

    public int numSongs(){
        return songCollector.getSize();
    }


}
