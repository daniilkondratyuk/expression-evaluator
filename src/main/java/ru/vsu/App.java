package ru.vsu;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите математическое выражение (для выхода введите 'exit'):");
            ExpressionEvaluator evaluator = new ExpressionEvaluator();

            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine();
                if ("exit".equalsIgnoreCase(input)) {
                    break;
                }

                if (input.trim().isEmpty()) {
                    continue;
                }

                try {
                    double result = evaluator.evaluate(input, scanner);
                    System.out.println("Результат: " + result);
                } catch (Exception e) {
                    System.err.println("Ошибка! " + e.getMessage());
                }
            }
        }

        System.out.println("Программа завершена.");
    }
}