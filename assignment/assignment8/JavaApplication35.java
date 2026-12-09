/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication35;

/**
 *
 * @author yossi
 */
public class JavaApplication35 {

    /**
     * @param args the command line arguments
     */
  
    public static void main(String[] args) {

        Lecturer lec = new Lecturer(
                101, "Ahmed", 10000, "Computer Science", 3
        );

        AdministrativeEmployee admin = new AdministrativeEmployee(
                102, "Mohamed", 8000, "HR", 160
        );

        System.out.println("=== Lecturer Information ===");
        lec.displayInfo();

        System.out.println("Lecturer Salary: " + lec.calculateSalary());

        System.out.println("\n=== Administrative Employee Information ===");
        admin.displayInfo();

        System.out.println("Admin Salary: " + admin.calculateSalary());
        System.out.println("\n=== Bonus Test ===");
        System.out.println("Lecturer Salary with Bonus: "
                + lec.calculateSalary(2000));

        System.out.println("Admin Salary with Bonus: "
                + admin.calculateSalary(1500));

        System.out.println("\n=== toString Test ===");
        System.out.println(lec);
        System.out.println(admin);

        System.out.println("\n=== Polymorphism Test ===");

        Employee emp = new Lecturer(
                103, "Ali", 12000, "Software Engineering", 4
        );
        System.out.println("Salary: " + emp.calculateSalary());
    }
}

