package com.trainconsist;

import java.util.LinkedHashSet;
import java.util.Set;

public class TrainManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Train Consist Management App");
        System.out.println("=====================================");

        // Create LinkedHashSet to store bogies
        Set<String> trainFormation = new LinkedHashSet<>();

        // Add bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to add duplicate bogie
        trainFormation.add("Sleeper");

        // Display train formation
        System.out.println("\nTrain Formation:");
        System.out.println(trainFormation);

        // Display total bogies
        System.out.println("\nTotal Bogies : " + trainFormation.size());
    }
}