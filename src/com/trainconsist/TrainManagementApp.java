package com.trainconsist;

import java.util.LinkedList;

public class TrainManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Train Consist Management App");
        System.out.println("=====================================");

        // Create LinkedList to represent train consist
        LinkedList<String> trainConsist = new LinkedList<>();

        // Add bogies
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("\nInitial Train Consist:");
        System.out.println(trainConsist);

        // Insert Pantry Car at index 2
        trainConsist.add(2, "Pantry Car");

        System.out.println("\nAfter Adding Pantry Car:");
        System.out.println(trainConsist);

        // Remove first bogie
        trainConsist.removeFirst();

        // Remove last bogie
        trainConsist.removeLast();

        System.out.println("\nFinal Train Consist:");
        System.out.println(trainConsist);
    }
}