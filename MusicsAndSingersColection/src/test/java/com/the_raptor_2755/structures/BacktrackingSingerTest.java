package com.the_raptor_2755.structures;

import com.the_raptor_2755.model.Singer;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class BacktrackingSingerTest {

    private Singer[] singers  = {
            new Singer("Pepe", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("ZMaria", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Juan", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Carlita", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Anuel", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Ado", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Arta", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Amigo", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Lana", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Be:First", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Aaaaa", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("BTS", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("Aloha", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("ImagineDragons", "Mu bueno", LocalDate.of(2000, 3, 12)),
            new Singer("AinaTheEnd", "Mu bueno", LocalDate.of(2000, 3, 12)),


    };

    @Test
    public void backtrackingGetSingersFirstLetterTest(){

        BacktrackingSingers.backtrackingGetSingersFirstLetter(new Singer[4], singers, 'A', 0);

    }


    @Test
    public void backtrackingGetSingersFirstLetter3Test(){

        BacktrackingSingers.backtrackingGetSingersFirstLetter3(new Singer[4], singers, 'A', 0, new boolean[singers.length]);

    }

}
