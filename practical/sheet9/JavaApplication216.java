/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication216;

/**
 *
 * @author Student
 */
public class JavaApplication216 {

    /**
     * @param args the command line arguments
     */
 

    public static void processEmployee(Employee emp) {
        System.out.println(emp.getDetails());

        System.out.println(" -> Pay with standard $500 corporate bonus: $"
                + emp.calculatePay(500));

        if (emp instanceof Manager) {

            Manager m = (Manager) emp;

            System.out.println(" -> [Manager Specific Call] Department: "
                    + m.getDepartment());
        }

        if (emp instanceof Developer) {

            Developer d = (Developer) emp;

            System.out.println(" -> [Developer Specific Call] Language: "
                    + d.getProgrammingLanguage());
        }

        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("1. POLYMORPHIC METHOD PROCESSING & DOWNCASTING");
        System.out.println("================================================");

        Manager manager = new Manager(
                "Mohammed", 85000, "IT Operations", 12000
        );

        Developer dev1 = new Developer(
                "Salma", 75000, "Java"
        );

        processEmployee(manager);
        processEmployee(dev1);

        System.out.println("================================================");
        System.out.println("2. EQUALITY COMPARISON (== vs .equals())");
        System.out.println("================================================");

        Developer dev2 = new Developer(
                "Salma", 75000, "Java"
        );

        Developer dev3 = new Developer(
                "Salma", 75000, "Java"
        );

        System.out.println("Comparing emp2 (Developer) and emp3 (Developer):");

        System.out.println("emp2 == emp3       : " + (dev2 == dev3)
                + " (Reference Comparison)");

        System.out.println("emp2.equals(emp3)  : " + dev2.equals(dev3)
                + " (Content Comparison)");
    }
}
