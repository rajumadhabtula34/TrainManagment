package com.trainconsist;

import java.util.Arrays;

public class TrainManagementApp {

    public static void main(String[] args) {

        String[] bogieIds = {
                "BG305",
                "BG101",
                "BG450",
                "BG210",
                "BG125"
        };

        // Binary Search requires sorted data
        Arrays.sort(bogieIds);

        String searchId = "BG210";

        int low = 0;
        int high = bogieIds.length - 1;

        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = bogieIds[mid].compareTo(searchId);

            if (result == 0) {

                found = true;
                break;

            } else if (result < 0) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        if (found) {

            System.out.println(searchId + " Found.");

        } else {

            System.out.println(searchId + " Not Found.");

        }
    }
}