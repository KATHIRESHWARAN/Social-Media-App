package com.jaya.socialmediaapp.support;

import java.util.Scanner;

// create the singleton class for Scanner class
public class CreatedScanner {
    private static final Scanner scanner = new Scanner(System.in);

    private CreatedScanner(){}

    public static Scanner getScanner(){
        return scanner;
    }
}
