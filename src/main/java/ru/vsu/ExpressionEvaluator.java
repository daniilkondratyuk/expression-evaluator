package ru.vsu;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Класс для вычисления математических выражений.
 * Поддерживает числа, операторы, скобки и переменные.
 */
public class ExpressionEvaluator {

    /**
     * Вычисляет значение математического выражения.
     * Если в выражении есть переменные, запрашивает их значения у пользователя.
     *
     * @param expressionString строка с математическим выражением.
     * @param scanner          объект Scanner для чтения ввода пользователя.
     * @return результат вычисления.
     * @throws Exception в случае ошибки в выражении.
     */
    public double evaluate(String expressionString, Scanner scanner) throws Exception {

        Set<String> variables = new ExpressionBuilder(expressionString).build().getVariableNames();
        Map<String, Double> variableValues = new HashMap<>();

        if (!variables.isEmpty()) {
            System.out.println("Пожалуйста, введите значения для следующих переменных:");
            for (String varName : variables) {
                System.out.print(varName + " = ");
                while (!scanner.hasNextDouble()) {
                    System.err.println("Ошибка: введите числовое значение.");
                    System.out.print(varName + " = ");
                    scanner.next();
                }
                double value = scanner.nextDouble();
                variableValues.put(varName, value);
            }
            scanner.nextLine();
        }

        Expression expression = new ExpressionBuilder(expressionString)
                .variables(variables)
                .build();

        expression.setVariables(variableValues);

        return expression.evaluate();
    }
}