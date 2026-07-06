package com.trainconsist;

import java.util.HashSet;
import java.util.Set;

public class TrainManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Train Consist Management App");
        System.out.println("=====================================");

        // Create a HashSet to store unique bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Add bogie IDs
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");

        // Add duplicate IDs
        bogieIds.add("BG101");
        bogieIds.add("BG102");

        // Display unique bogie IDs
        System.out.println("\nUnique Bogie IDs:");
        System.out.println(bogieIds);

        // Display total unique IDs
        System.out.println("\nTotal Unique Bogies : " + bogieIds.size());
    }
}