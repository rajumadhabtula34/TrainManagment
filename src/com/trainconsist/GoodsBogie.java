package com.trainconsist;

public class GoodsBogie {

    private String shape;
    private String cargo;

    public GoodsBogie(String shape) {
        this.shape = shape;
    }

    public void assignCargo(String cargo) {

        if (shape.equals("Rectangular") && cargo.equals("Petroleum")) {

            throw new CargoSafetyException(
                    "Petroleum cannot be assigned to a Rectangular Bogie.");
        }

        this.cargo = cargo;

        System.out.println("Cargo Assigned Successfully.");
    }

    @Override
    public String toString() {
        return "Shape : " + shape + ", Cargo : " + cargo;
    }
}