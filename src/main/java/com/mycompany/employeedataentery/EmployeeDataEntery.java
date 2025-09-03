/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeedataentery;

/**
 *
 * @author payaf
 */
import java.util.Scanner;

/**
 * Application to validate employee data entry
 */
public class EmployeeDataEntery {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            // Employee number input
            System.out.print("Enter employee number (1000-9999): ");
            String empNumStr = input.nextLine();
            int empNum;

            try {
                empNum = Integer.parseInt(empNumStr);
            } catch (NumberFormatException e) {
                throw new EmployeeException(EmployeeMessages.messages[0]);
            }

            if (empNum < 1000) {
                throw new EmployeeException(EmployeeMessages.messages[1]);
            } else if (empNum > 9999) {
                throw new EmployeeException(EmployeeMessages.messages[2]);
            }

            // Hourly pay rate input
            System.out.print("Enter hourly pay rate (9.00 - 25.00): ");
            String payRateStr = input.nextLine();
            double payRate;

            try {
                payRate = Double.parseDouble(payRateStr);
            } catch (NumberFormatException e) {
                throw new EmployeeException(EmployeeMessages.messages[3]);
            }

            if (payRate < 9.00) {
                throw new EmployeeException(EmployeeMessages.messages[4]);
            } else if (payRate > 25.00) {
                throw new EmployeeException(EmployeeMessages.messages[5]);
            }

            // Success case
            System.out.println("Valid Employee data");

        } catch (EmployeeException e) {
            System.out.println(e.getMessage());
        } finally {
            input.close();
        }
    }
}
