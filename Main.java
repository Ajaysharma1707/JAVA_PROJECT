package com.wipro.bank.main;

import java.util.Scanner;
import com.wipro.bank.service.bankService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        bankService bankService = new bankService();
        System.out.print("Enter tenure : ");
        int tenure = scanner.nextInt();
        System.out.print("Enter principal amount: ");
        float principal = scanner.nextFloat();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter gender : ");
        String gender = scanner.next();

        bankService.calculate(principal, tenure, age, gender);

        scanner.close();
    }
}