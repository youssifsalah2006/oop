/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication33;

/**
 *
 * @author yossi
 */
  
import java.util.Scanner;
public class JavaApplication33 {

    /**
     * @param args the command line arguments
     */
    

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = input.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {

            input.nextLine();

            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter ID: ");
            int id = input.nextInt();

            System.out.print("Enter salary: ");
            double salary = input.nextDouble();

            employees[i] = new Employee(name, id, salary);
        }
        if (n > 0) {
            employees[0].increaseSalary(10);
        }

        System.out.println("\nEmployees Information:");

        for (int i = 0; i < n; i++) {

            System.out.println("\nEmployee " + (i + 1));

            System.out.println("Name: " +
                    employees[i].getEmployeeName());

            System.out.println("ID: " +
                    employees[i].getEmployeeID());

            System.out.println("Salary: " +
                    employees[i].getSalary());

            System.out.println("High Salary: " +
                    employees[i].isHighSalary());
        }
    }
}
