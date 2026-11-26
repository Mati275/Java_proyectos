package com.the_raptor_2755.structures;


import com.the_raptor_2755.model.Singer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class BinaryTreeCompTest {

    private BinaryTreeComp<Singer> treeComp;
    private Singer[] singers  = {
            new Singer("Pepe", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("ZMaria", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Juan", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Carlita", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("BadBunny", "Mu bueno", LocalDate.of(2000, 3, 12)),

    };

    @BeforeEach
    public void setup(){
        treeComp = new BinaryTreeComp<>();
    }

    @Test
    public void addTest() throws Exception {

        treeComp.add(singers[0]);
        treeComp.add(singers[1]);
        treeComp.add(singers[2]);
        treeComp.add(singers[3]);
        treeComp.add(singers[4]);


        Assertions.assertFalse( treeComp.isVoid() );

    }

    @Test
    public void deleteTest() throws Exception {
        treeComp.add(singers[0]);
        treeComp.delete(singers[0]);

        Assertions.assertTrue( treeComp.isVoid() );

    }

    @Test
    public void getByPosTest(){

        treeComp.add(singers[0]);
        treeComp.add(singers[1]);
        treeComp.add(singers[2]);
        treeComp.add(singers[3]);
        treeComp.add(singers[4]);

        Assertions.assertEquals( treeComp.getByPos(5), singers[1] );

    }

    @Test
    public void toStringTest(){
        treeComp.add(singers[0]);
        treeComp.add(singers[1]);
        treeComp.add(singers[2]);
        treeComp.add(singers[3]);
        treeComp.add(singers[4]);

        System.out.println(treeComp.toString());
    }






}
