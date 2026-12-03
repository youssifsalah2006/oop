/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication210;

/**
 *
 * @author Student
 */

    import java.util.Objects;

public class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() +
               ", Number of Doors: " + numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof Car))
            return false;

        Car other = (Car) o;

        return Objects.equals(this.brand, other.brand)
                && this.numDoors == other.numDoors;
    }
}


