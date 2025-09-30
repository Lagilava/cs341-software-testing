/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs341assignment1part2;

public class TestDriver {
    public static void main(String[] args) {
        System.out.println("TC1: " + CalcLateFee.computeLateFee(-1, 1, 1)); // Invalid daysOverdue
        System.out.println("TC2: " + CalcLateFee.computeLateFee(0, 1, 1));  // Zero daysOverdue
        System.out.println("TC3: " + CalcLateFee.computeLateFee(1, 1, 1));  // Normal Book, Student, 1 day
        System.out.println("TC4: " + CalcLateFee.computeLateFee(7, 1, 1));  // Normal Book, Student, 7 days
        System.out.println("TC5: " + CalcLateFee.computeLateFee(8, 1, 1));  // Normal Book, Student, 8 days
        System.out.println("TC6: " + CalcLateFee.computeLateFee(14, 1, 1)); // Normal Book, Student, 14 days
        System.out.println("TC7: " + CalcLateFee.computeLateFee(15, 1, 1)); // Normal Book, Student, 15 days
        System.out.println("TC8: " + CalcLateFee.computeLateFee(1, 1, 2));  // Normal Book, Staff, 1 day
        System.out.println("TC9: " + CalcLateFee.computeLateFee(14, 1, 2)); // Normal Book, Staff, 14 days
        System.out.println("TC10: " + CalcLateFee.computeLateFee(15, 1, 2)); // Normal Book, Staff, 15 days
        System.out.println("TC11: " + CalcLateFee.computeLateFee(1, 2, 1));  // Reference Book, Student, 1 day
        System.out.println("TC12: " + CalcLateFee.computeLateFee(1, 2, 2));  // Reference Book, Staff, 1 day
        System.out.println("TC13: " + CalcLateFee.computeLateFee(5, 0, 1));  // Invalid bookType
        System.out.println("TC14: " + CalcLateFee.computeLateFee(5, 1, 0));  // Invalid memberType
        System.out.println("TC15: " + CalcLateFee.computeLateFee(10, 1, 1)); // Normal Book, Student, mid-range
        System.out.println("TC16: " + CalcLateFee.computeLateFee(10, 1, 2)); // Normal Book, Staff, mid-range
        System.out.println("TC17: " + CalcLateFee.computeLateFee(5, 2, 1));  // Reference Book, Student, mid-range
        System.out.println("TC18: " + CalcLateFee.computeLateFee(0, 0, 1));  // Invalid combination at boundary
        System.out.println("TC19: " + CalcLateFee.computeLateFee(100, 2, 1)); // Large days overdue for Reference
        System.out.println("TC20: " + CalcLateFee.computeLateFee(0, 1, 0));  // Edge case near zero
        System.out.println("TC21: " + CalcLateFee.computeLateFee(50, 2, 2)); // Reference Book, Staff, large days
        System.out.println("TC22: " + CalcLateFee.computeLateFee(-1, 0, 0)); // All invalid inputs
    }
}