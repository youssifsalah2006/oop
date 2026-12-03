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
public class JavaApplication210 {

    /**
     * @param args the command line arguments
     */


    public static void inspectVehicle(Vehicle v) {

        System.out.println(v.getSpecs());

        if (v instanceof Car) {

            Car c = (Car) v;

            System.out.println("This is a Car");
            System.out.println("Number of Doors: " + c.getNumDoors());

        } 
        else if (v instanceof Bicycle) {

            Bicycle b = (Bicycle) v;

            System.out.println("This is a Bicycle");
            System.out.println("Has Basket: " + b.isHasBasket());

        } 
        else {

            System.out.println("Unknown Vehicle Type");
        }
    }

    public static void main(String[] args) {

        Vehicle v1 = new Car("Toyota", 4);
        Vehicle v2 = new Car("Toyota", 4);
        Vehicle v3 = new Bicycle("Giant", true);


        System.out.println("----- Vehicle 1 -----");
        inspectVehicle(v1);

        System.out.println("\n----- Vehicle 2 -----");
        inspectVehicle(v2);

        System.out.println("\n----- Vehicle 3 -----");
        inspectVehicle(v3);
        System.out.println("\n----- Comparing Cars -----");

        System.out.println("Using == : " + (v1 == v2));

        System.out.println("Using equals(): " + v1.equals(v2));
    }
}
