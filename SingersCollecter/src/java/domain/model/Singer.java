package java.domain.model;

import java.security.InvalidParameterException;

public class Singer implements Comparable<Singer>, Identifiable{

    // ATTRIBUTTES

    private String name;
    private int age;

    // The city where the singer was born
    private String cityBirth;

    private IList<Song> songs;


    private int id;
    private static int nextId;


    // CONSTRUCTOR
    public Singer( String name, int age, String cityBirth ){

        this.name = name;
        this.age = age;
        this.cityBirth = cityBirth;

        songs = null;

        this.id = nextId;
        nextId ++;
    }

    // GETTERS

    @Override
    public int getId(){
        return id;
    }





    // ************
    // OTHER METHODS
    // ************

    @Override
    public boolean equals(Object obj) {

        // If the object is a singer, we can use it safely
        if( obj instanceof Singer){
            return compareTo( (Singer) obj) == 0;
        }

        throw new InvalidParameterException("You are trying to compare a Singer with another type of object");

    }

    @Override
    public int compareTo(Singer o) {
        return this.getId() - o.getId();
    }

}
