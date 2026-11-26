package com.the_raptor_2755.model;

import com.the_raptor_2755.structures.LinkedListNoHeader;

import java.time.LocalDate;

public class Singer implements Identifiable<Singer>{

    // ATTRIBUTTES
    private String name;
    private String description;
    private LocalDate birthDate;

    private LinkedListNoHeader songs;

    private int id;
    private static int nextId = 0;


    // CONSTRUCTORS
    public Singer(String name, String description, LocalDate birthDate, LinkedListNoHeader songs){

        this.name = name;
        this.description = description;
        this.birthDate = birthDate;

        this.songs = songs;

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
        return "";
    }










}

// ATTRIBUTTES

// CONSTRUCTORS

// GETTERS - SETTERS

// ***************
// OTHER METHODS
// ***************