package com.trainconsist;

public class TrainManagementApp {

    public static void main(String[] args) {

        try {

            Bogie sleeper = new Bogie("Sleeper", 72);
            System.out.println(sleeper);

            Bogie acChair = new Bogie("AC Chair", -10);
            System.out.println(acChair);

        }
        catch (InvalidCapacityException e) {

            System.out.println(e.getMessage());

        }

        System.out.println("Program Continues...");
    }
}