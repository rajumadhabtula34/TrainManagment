package com.trainconsist;

import java.util.ArrayList;
import java.util.List;

public class TrainManagementApp {

    public static void main(String[] args) {

        List<String> bogies = new ArrayList<>();

        try {

            searchBogie(bogies, "BG210");

        } catch (IllegalStateException e) {

            System.out.println("Error : " + e.getMessage());

        }

        System.out.println("Program Continues...");
    }

    public static void searchBogie(List<String> bogies, String searchId) {

        if (bogies.isEmpty()) {

            throw new IllegalStateException(
                    "Train consist is empty. Search cannot be performed.");
        }

        boolean found = false;

        for (String id : bogies) {

            if (id.equals(searchId)) {

                found = true;
                break;
            }
        }

        if (found) {

            System.out.println(searchId + " Found.");

        } else {

            System.out.println(searchId + " Not Found.");
        }
    }
}