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

    
public class Developer extends Employee {

    private String programmingLanguage;

    public Developer(String name, double baseSalary,
                     String programmingLanguage) {

        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculatePay() {
        return baseSalary * 1.10;
    }

    @Override
    public String getDetails() {
        return "Developer: " + name +
               " | Language: " + programmingLanguage +
               " | Total Pay: " + calculatePay();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Developer))
            return false;

        Developer other = (Developer) obj;

        return this.programmingLanguage.equals(other.programmingLanguage)
                && Double.compare(this.baseSalary,
                                  other.baseSalary) == 0;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }
}


