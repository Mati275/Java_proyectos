package com.the_raptor_2755.UI;

import com.the_raptor_2755.service.StorageService;

import java.util.Scanner;

public class Main {

    StorageService storage;
    Scanner scanner;

    public static void main(String[] args){
        StorageService storage;
        Scanner scanner = new Scanner(System.in);

        int intAnswer;
        char charAnswer;


        System.out.print("Welcome to the storage! Do u wanna enter? ('y' for yes, any other letter for no): ");
        charAnswer = scanner.next().charAt(0);

        if( !entryStorageAnswer( charAnswer ) ){
            System.exit(0);
        }





    }


    private static void programLoop(StorageService storage){

    }

    /**
     *
     * @param answer
     * @return true if the answer of the user is 'y', false otherwise
     */
    private static boolean entryStorageAnswer(char answer){

        return answer == 'y';

    }





}
