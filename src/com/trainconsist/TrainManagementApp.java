package com.trainconsist;

public class TrainManagementApp {

    public static void main(String[] args) {

        String[] bogieIds = {
                "BG101",
                "BG305",
                "BG210",
                "BG450",
                "BG125"
        };

        String searchId = "BG210";

        boolean found = false;

        for (String id : bogieIds) {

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