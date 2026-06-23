package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập dữ liệu
        System.out.print("Nhập cân nặng (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Nhập chiều cao (m): ");
        double height = scanner.nextDouble();

        // Tính BMI
        double bmi = weight / (height * height);

        // In kết quả
        System.out.printf("Chỉ số BMI = %.2f", bmi);

        scanner.close();
    }
}