package com.the_raptor_2755.structures;

import com.the_raptor_2755.model.Singer;

public class BacktrackingSingers {


    /**
     * Can repeat singer 4 times
     * @param singerSol an array of singers with a size of 4
     * @param singers all the positions are with a singer, any null position it will drive into an error
     * @param letter
     * @param level the level of the "espai de cerca" created artificially, always initialized with 0
     */
    public static void backtrackingGetSingersFirstLetter(Singer[] singerSol, Singer[] singers, char letter, int level){


        for( int i = 0; i < singers.length; i ++ ){



            // Is acceptable
            if( level < 4 ) {

                // Put the value to the solution array
                singerSol[level] = singers[i];

                // Is solution
                if( level == 3 && singerSol[level].getName().indexOf(letter) == 0 ){
                    printAllSingers(singerSol);
                }


                // Can be solution
                else if( singerSol[level].getName().indexOf(letter) == 0 ){

                    backtrackingGetSingersFirstLetter(singerSol, singers, letter, level + 1);

                }
                // Isn't solution

                // Quit this solution and prove another one (It can be because isn't acceptable, can't be solution, or is solution but we need another one)
                singerSol[level] = null;
            }


        }


    }


    /**
     * Can repeat singer 4 times (optimized version)
     * @param singerSol an array of singers with a size of 4
     * @param singers all the positions are with a singer, any null position it will drive into an error
     * @param letter
     * @param level the level of the "espai de cerca" created artificially, always initialized with 0
     */
    public static void backtrackingGetSingersFirstLetter2(Singer[] singerSol, Singer[] singers, char letter, int level){


        for( int i = 0; i < singers.length; i ++ ){


            // Put the value to the solution array
            singerSol[level] = singers[i];

            // Is solution
            if( level == 3 && singerSol[level].getName().indexOf(letter) == 0 ){
                printAllSingers(singerSol);
            }


            // 1. Is acceptable, 2. Can be solution
            else if( level < 4 && singerSol[level].getName().indexOf(letter) == 0 ){

                backtrackingGetSingersFirstLetter2(singerSol, singers, letter, level + 1);

            }
            // Isn't solution

            // Quit this solution and prove another one (It can be because isn't acceptable, can't be solution, or is solution but we need another one)
            //singerSol[level] = null; // isn't necessary if in the solution we must be on lvl 4



        }


    }

    /**
     * Can't repeat singer
     * @param singerSol an array of singers with a size of 4
     * @param singers all the positions are with a singer, any null position it will drive into an error
     * @param letter
     * @param level the level of the "espai de cerca" created artificially, always initialized with 0
     * @param marked an array of bool, has the same size of "singers"
     */
    public static void backtrackingGetSingersFirstLetter3(Singer[] singerSol, Singer[] singers, char letter, int level, boolean[] marked){


        for( int i = 0; i < singers.length; i ++ ){


            // Is acceptable
            if( marked[i] == false ){

                // Put the value to the solution array
                singerSol[level] = singers[i];
                marked[i] = true;

                // Is solution
                if( level == 3 && singerSol[level].getName().indexOf(letter) == 0 ){
                    printAllSingers(singerSol);
                }


                // 1. Is acceptable, 2. Can be solution
                else if( level < 4 && singerSol[level].getName().indexOf(letter) == 0 ){

                    backtrackingGetSingersFirstLetter3(singerSol, singers, letter, level + 1, marked);

                }
                // Isn't solution

                // Quit this solution and prove another one (It can be because isn't acceptable, can't be solution, or is solution but we need another one)
                singerSol[level] = null;
                marked[i] = false;

            }

        }


    }

    /**
     * Can't repeat singer
     * @param singerSol an array of singers with a size of 4
     * @param singers all the positions are with a singer, any null position it will drive into an error
     * @param letter
     * @param level the level of the "espai de cerca" created artificially, always initialized with 0
     * @param marked an array of bool, has the same size of "singers"
     */
    public static void backtrackingGetSingersFirstLetterBestSol(Singer[] singerSol, Singer[] singers, char letter, int level, boolean[] marked){


        for( int i = 0; i < singers.length; i ++ ){


            // Is acceptable
            if( marked[i] == false ){

                // Put the value to the solution array
                singerSol[level] = singers[i];
                marked[i] = true;

                // Is solution
                if( level == 3 && singerSol[level].getName().indexOf(letter) == 0 ){

                    if( // Condition to be best solution (important: add the param of the table of the best solution) ){
                        

                    }

                    printAllSingers(singerSol);
                }


                // 1. Is acceptable, 2. Can be solution
                else if( level < 4 && singerSol[level].getName().indexOf(letter) == 0 ){

                    backtrackingGetSingersFirstLetter3(singerSol, singers, letter, level + 1, marked);

                }
                // Isn't solution

                // Quit this solution and prove another one (It can be because isn't acceptable, can't be solution, or is solution but we need another one)
                singerSol[level] = null;
                marked[i] = false;

            }

        }


    }


    private static void printAllSingers(Singer[] singers){

        for (int i = 0; i < singers.length; i++){
            System.out.println(singers[i].getName());
        }
        System.out.println("\n\n\n");

    }




}
