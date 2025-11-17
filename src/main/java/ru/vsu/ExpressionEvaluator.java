package ru.vsu;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Класс для вычисления математических выражений.
 * Поддерживает числа, операторы, скобки и переменные.
 */
public class ExpressionEvaluator {

    /**
     * Находит все уникальные последовательности букв в строке, которые могут быть
     * переменными.
     * 
     * @param expressionString Входное выражение.
     * @return Множество потенциальных имен переменных.
     */
    private Set<String> findVariables(String expressionString) {
        Set<String> variables = new HashSet<>();
        // Регулярное выражение для поиска всех слов, состоящих из букв
        Pattern pattern = Pattern.compile("[a-zA-Z]+");
        Matcher matcher = pattern.matcher(expressionString);
        while (matcher.find()) {
            variables.add(matcher.group());
        }
        return variables;
    }

    /**
     * Вычисляет значение математического выражения.
     * Если в выражении есть переменные, запрашивает их значения у пользователя.
     *
     * @param expressionString строка с математическим выражением.
     * @param scanner          объект Scanner для чтения ввода пользователя.
     * @return результат вычисления.
     */
    public double evaluate(String expressionString, Scanner scanner) {
        // 1. Находим все возможные переменные в строке (например, "x", "y")
        Set<String> potentialVariables = findVariables(expressionString);

        // 2. Создаем построитель и СРАЗУ объявляем все найденные переменные
        ExpressionBuilder builder = new ExpressionBuilder(expressionString)
                .variables(potentialVariables);

        // 3. Теперь безопасно строим выражение. Ошибки "Unknown variable" не будет.
        Expression expression = builder.build();

        // 4. Получаем фактический список переменных, которые распознала библиотека.
        // Это отсеет встроенные функции (sin, cos), если они попали в наш список.
        Set<String> actualVariables = expression.getVariableNames();
        Map<String, Double> variableValues = new HashMap<>();

        // 5. Если переменные действительно есть, запрашиваем их значения
        if (!actualVariables.isEmpty()) {
            System.out.println("Пожалуйста, введите значения для следующих переменных:");
            for (String varName : actualVariables) {
                System.out.print(varName + " = ");
                while (!scanner.hasNextDouble()) {
                    System.err.println("Ошибка: введите числовое значение.");
                    System.out.print(varName + " = ");
                    scanner.next(); // Очищаем неверный ввод
                }
                double value = scanner.nextDouble();
                variableValues.put(varName, value);
            }
            // Потребляем оставшийся символ новой строки после ввода последнего числа
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
        }

        // 6. Устанавливаем значения для переменных
        expression.setVariables(variableValues);

        // 7. Вычисляем результат
        return expression.evaluate();
    }
}