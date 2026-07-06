package com.trainconsist;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TrainManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Train Consist Management App");
        System.out.println("=====================================");

        // Create a list of bogies
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));

        // Sort bogies by capacity
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("\nPassenger Bogies Sorted by Capacity:");

        for (Bogie bogie : bogies) {
            System.out.println(bogie);
        }
    }
}