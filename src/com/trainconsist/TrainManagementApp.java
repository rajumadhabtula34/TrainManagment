package com.trainconsist;

import java.util.ArrayList;
import java.util.List;

public class TrainManagementApp {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("   Train Consist Management App");
        System.out.println("=====================================");

        // Create list of goods bogies
        List<GoodsBogie> goodsBogies = new ArrayList<>();

        goodsBogies.add(new GoodsBogie("Rectangular", "Coal"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Rectangular", "Cement"));

        // Safety validation
        boolean safe = goodsBogies.stream()
                .allMatch(bogie ->
                        !bogie.getShape().equals("Cylindrical")
                        || bogie.getCargo().equals("Petroleum"));

        if (safe) {
            System.out.println("\nTrain is Safety Compliant.");
        } else {
            System.out.println("\nTrain is NOT Safety Compliant.");
        }
    }
}