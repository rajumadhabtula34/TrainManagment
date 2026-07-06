package com.trainconsist;

import java.util.ArrayList;
import java.util.List;

public class TrainManagementApp {

    public static void main(String[] args) {

        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("General", 90));
        bogies.add(new Bogie("Luxury", 40));

        // ---------------- Loop ----------------

        long startLoop = System.nanoTime();

        int totalLoop = 0;

        for (Bogie bogie : bogies) {
            totalLoop += bogie.getCapacity();
        }

        long endLoop = System.nanoTime();

        // ---------------- Stream ----------------

        long startStream = System.nanoTime();

        int totalStream = bogies.stream()
                                .mapToInt(Bogie::getCapacity)
                                .sum();

        long endStream = System.nanoTime();

        System.out.println("Loop Total Capacity : " + totalLoop);
        System.out.println("Loop Time : "
                + (endLoop - startLoop) + " ns");

        System.out.println();

        System.out.println("Stream Total Capacity : " + totalStream);
        System.out.println("Stream Time : "
                + (endStream - startStream) + " ns");
    }
}