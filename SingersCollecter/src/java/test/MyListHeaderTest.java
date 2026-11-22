package java.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.domain.exeptions.ElementInListException;
import java.domain.model.IList;
import java.domain.model.MyListHeader;
import java.domain.model.Singer;

import static org.junit.jupiter.api.Assertions.*;

public class MyListHeaderTest {

    private IList<Singer> list;

    private Singer singer1, singer2, singer3;

    @BeforeEach
    void setup() throws ElementInListException {
        list = new MyListHeader<Singer>();

        singer1 = new Singer("Juan", 12, "Mataro");
        singer2 = new Singer("Maria", 15, "barcelona");
        singer3 = new Singer("Juan luis", 22, "Andorra la Vella");

    }

    @Test
    void testIsEmpty(){
        assertTrue(list.isEmpty());
    }

    @Test
    void testAdd(){

        try{
            list.add(singer1);

        } catch (ElementInListException err){

        }

        assertFalse(list.isEmpty());

    }


}
