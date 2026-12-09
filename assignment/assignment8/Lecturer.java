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

public class Lecturer extends Employee {

    private String specialization;
    private int numberOfCourses;

    public Lecturer(int employeeId, String name, double basicSalary,
                    String specialization, int numberOfCourses) {

        super(employeeId, name, basicSalary);
        this.specialization = specialization;
        this.numberOfCourses = numberOfCourses;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + (numberOfCourses * 1000);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Number of Courses: " + numberOfCourses);
    }
    @Override
    public String toString() {
        return super.toString() +
               "\nSpecialization: " + specialization +
               "\nNumber of Courses: " + numberOfCourses;
    }
}
