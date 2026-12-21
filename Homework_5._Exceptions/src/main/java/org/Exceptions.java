package org;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Exceptions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double res = 0;
        try {
            System.out.println("Ведите первое число: ");
            double num1 = scanner.nextDouble();
            System.out.println("Введите второе число: ");
            double num2 = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("Действие: ");
            String action = scanner.nextLine();

            switch (action) {
                case "+":
                    res = num1 + num2;
                    break;
                case "-":
                    res = num1 - num2;
                    break;
                case "*":
                    res = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        throw new ArithmeticException("Деление на ноль");
                    }
                    res = num1 / num2;
                    break;
                default:
                    System.out.println("Неизвестное действие");
                    return;
            }
            if (Double.isInfinite(res) || Double.isNaN(res)) {
                throw new ArithmeticException("Переполнение");
            }

            System.out.println("Результат: " + res);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage()); // Ловит ошибку (деление на ноль)
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: неверный ввод");     // Ловит неверное введение (abc)
        } finally {
            scanner.close();
        }
    }
}