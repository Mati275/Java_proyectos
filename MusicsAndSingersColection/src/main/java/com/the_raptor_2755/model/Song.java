package com.the_raptor_2755.model;

import java.time.LocalDate;

public class Song implements Identifiable<Song>{

    // ATTRIBUTTES
    private String name;
    private String lyrics;
    private LocalDate dateRelease;

    private int id;
    private static int nextId = 0;

    // CONSTRUCTORS
    public Song(String name, String lyrics, LocalDate dateRelease){
        this.name = name;
        this.lyrics = lyrics;
        this.dateRelease = dateRelease;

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


    @Override
    public int compareTo(Song o) {
        return this.id - o.id;
    }




}


// ATTRIBUTTES

// CONSTRUCTORS

// GETTERS - SETTERS

// ***************
// OTHER METHODS
// ***************