package com.aba.grade;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GradeCalculator calculator = new GradeCalculator();

        System.out.println("================================");
        System.out.println("    STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Subject " + (i + 1) + " Marks: ");
            marks[i] = scanner.nextInt();
        }

        int total = calculator.calculateTotal(marks);

        double percentage = calculator.calculatePercentage(total, 5);

        String grade = calculator.calculateGrade(percentage);

        String result = calculator.calculateResult(marks);

        System.out.println("\n========== RESULT ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total + " / 500");
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Grade        : " + grade);
        System.out.println("Result       : " + result);
        System.out.println("============================");

        scanner.close();
    }
}