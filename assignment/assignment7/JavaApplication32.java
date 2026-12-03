/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication32;

/**
 *
 * @author yossi
 */

import java.util.Scanner;

public class JavaApplication32 {

    /**
     * @param args the command line arguments
     */
    


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = input.nextDouble();

        System.out.print("Enter width: ");
        double width = input.nextDouble();

        Rectangle r = new Rectangle(length, width);

        System.out.println("\nRectangle Information:");

        System.out.println("Length: " + r.getLength());
        System.out.println("Width: " + r.getWidth());
        System.out.println("Area: " + r.calculateArea());
        System.out.println("Is Square: " + r.isSquare());
    }
}
