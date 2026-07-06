package com.trainconsist;

public class TrainManagementApp {

    public static void main(String[] args) {

        GoodsBogie bogie = new GoodsBogie("Rectangular");

        try {

            bogie.assignCargo("Petroleum");

        }
        catch (CargoSafetyException e) {

            System.out.println("Error : " + e.getMessage());

        }
        finally {

            System.out.println("Cargo Assignment Process Completed.");

        }

        System.out.println("Program Continues...");
    }

}