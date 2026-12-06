/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication78;

/**
 *
 * @author STUDENT
 */
public class JavaApplication78 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Circle c = new Circle ("Red",5);
       c.displayColor();
       System.out.println("Area:"+ c.calculateArea());
    }
    
}
