package com.the_raptor_2755.model;

import java.time.LocalDate;

public class Song implements Identifiable<Song>{

    // ATTRIBUTTES
    private String name;
    private String lyrics;
    private LocalDate releaseDate;

    private int id;
    private static int nextId = 0;

    // CONSTRUCTORS
    public Song(String name, String lyrics, LocalDate releaseDate){
        this.name = name;
        this.lyrics = lyrics;
        this.releaseDate = releaseDate;

        this.id = nextId;
        nextId ++;
    }


    // GETTERS - SETTERS

    @Override
    public int getId() {
        return id;
    }

    // ***************
    // OTHER METHODS
    // ***************


    // Comparable by their names
    @Override
    public int compareTo(Song o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    // Equals by their id
    @Override
    public boolean equals( Object o ){
        Song song;

        if( o instanceof Song){

            song = (Song) o;
            return this.id - song.id == 0;

        }

        return false;
    }


    @Override
    public String toString(){
        return name + "(" + (LocalDate.now().getYear() - releaseDate.getDayOfYear()) + ")";
    }




}


// ATTRIBUTTES

// CONSTRUCTORS

// GETTERS - SETTERS

// ***************
// OTHER METHODS
// ***************