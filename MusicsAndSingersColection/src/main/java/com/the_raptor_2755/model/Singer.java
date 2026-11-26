package com.the_raptor_2755.model;

import com.the_raptor_2755.structures.LinkedListNoHeader;

import java.time.LocalDate;


/**
 * Class that defines a singer
 * <p>
 * Specifications:<p>
 * - The singer always starts with only one song.<p>
 * - The singers are the same depending on their id<p>
 * - The relation of order of the singers are their name<p>
 *
 * @author TheRaptor2755
 * @version 1.0
 */
public class Singer implements Identifiable<Singer>{

    // ATTRIBUTTES
    private String name;
    private String description;
    private LocalDate birthDate;

    private LinkedListNoHeader<Song> songs;

    private int id;
    private static int nextId = 0;


    // CONSTRUCTORS
    public Singer(String name, String description, LocalDate birthDate, Song song){

        this.name = name;
        this.description = description;
        this.birthDate = birthDate;

        if( song != null )
            songs = new LinkedListNoHeader<>(song); // Always start with one song
        else
            songs = new LinkedListNoHeader<>();

        this.id = nextId;
        nextId++;

    }

    public Singer(String name, String description, LocalDate birthDate){
        this(name, description, birthDate, null);
    }


    // ***************
    // OTHER METHODS
    // ***************

    // GETTERS - SETTERS
    @Override
    public int getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    // SONGS METHODS

    public void addSong(Song song){
        songs.add(song);
    }

    public void deleteSong(Song song){
        songs.delete(song);
    }

    public Song[] songsToArray(){
        return songs.toArray(new Song[0]);
    }

    public boolean isOnList(Song song){
        return songs.isOnList(song);
    }

    public boolean hasSongs(){
        return !songs.isVoid();
    }

    public String songsToString(){
        return songs.toString();
    }

    public Song getSongByPos(int pos){
        return songs.getByPos(pos);
    }



    // The same by their id
    @Override
    public boolean equals(Object o){
        Singer singer;

        if( o instanceof Singer ){

            singer = (Singer) o;
            return this.id - singer.id == 0;

        }

        return false;
    }



    // Comparable by their name
    @Override
    public int compareTo(Singer o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    @Override
    public String toString(){
        return name + "(" + (LocalDate.now().getYear() - birthDate.getYear()) + ")" ;
    }










}

// ATTRIBUTTES

// CONSTRUCTORS

// GETTERS - SETTERS

// ***************
// OTHER METHODS
// ***************