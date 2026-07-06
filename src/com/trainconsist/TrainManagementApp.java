package com.trainconsist;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Train Consist Management App");
        System.out.println("=====================================");

        // Create list of passenger bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));

        // Filter bogies with capacity greater than 60
        List<Bogie> filteredBogies = bogies.stream()
                                           .filter(b -> b.getCapacity() > 60)
                                           .collect(Collectors.toList());

        System.out.println("\nPassenger Bogies with Capacity > 60:");

        filteredBogies.forEach(System.out::println);
    }
}