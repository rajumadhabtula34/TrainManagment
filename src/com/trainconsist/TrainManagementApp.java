
package com.trainconsist;

import java.util.ArrayList;
import java.util.List;

public class TrainManagementApp {

    public static void main(String[] args) {

        // Welcome message
        System.out.println("==================================");
        System.out.println(" Train Consist Management App");
        System.out.println("==================================");

        // Creating an empty train consist
        List<String> trainConsist = new ArrayList<>();

        // Display initial bogie count
        System.out.println("Train consist initialized successfully.");
        System.out.println("Initial Bogie Count : " + trainConsist.size());
    }
}