package com.the_raptor_2755.structures;

import com.the_raptor_2755.model.Singer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class LinkedListNoHeaderTest {

    private LinkedListNoHeader<Singer> list;
    private Singer[] singers  = {
        new Singer("Carlos", "Mu bueno", LocalDate.of(2000, 3, 12)),
                new Singer("Maria", "Mu bueno", LocalDate.of(2000, 3, 12)),
                new Singer("Juan", "Mu bueno", LocalDate.of(2000, 3, 12)),
                new Singer("Carlita", "Mu bueno", LocalDate.of(2000, 3, 12)),
                new Singer("BadBunny", "Mu bueno", LocalDate.of(2000, 3, 12)),

    };

    @BeforeEach
    public void setUp() {
        list = new LinkedListNoHeader<>();

    }

    @Test
    public void testAdd(){
        list.add(singers[0]);

        Assertions.assertFalse(list.isVoid());
        Assertions.assertTrue(list.getByPos(1).equals(singers[0]));

    }

    @Test
    public void testDelete(){
        list.add(singers[0]);

        list.delete(singers[0]);

        Assertions.assertTrue(list.isVoid());

    }

    @Test
    public void testGetByPos(){
        list.add(singers[0]);
        list.add(singers[1]);
        list.add(singers[2]);
        list.add(singers[3]);

        Assertions.assertTrue(list.getByPos(1).equals(singers[0]));
        Assertions.assertTrue(list.getByPos(2).equals(singers[1]));
        Assertions.assertTrue(list.getByPos(3).equals(singers[2]));
        Assertions.assertTrue(list.getByPos(4).equals(singers[3]));


    }

    @Test
    public void testToArray(){
        list.add(singers[0]);
        list.add(singers[1]);
        list.add(singers[2]);
        list.add(singers[3]);
        list.add(singers[4]);

        Singer[] newSingers = list.toArray( new Singer[0] );

        Assertions.assertTrue(newSingers[0].equals(singers[0]));
        Assertions.assertTrue(newSingers[1].equals(singers[1]));
        Assertions.assertTrue(newSingers[2].equals(singers[2]));
        Assertions.assertTrue(newSingers[3].equals(singers[3]));
        Assertions.assertTrue(newSingers[4].equals(singers[4]));


    }

    @Test
    public void toStringTest(){
        list.add(singers[0]);
        list.add(singers[1]);
        list.add(singers[2]);
        list.add(singers[3]);
        list.add(singers[4]);

        System.out.println(list.toString());
    }



}
