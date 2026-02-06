import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Calculator {
    private final NumberConverter converter = new NumberConverter();
    private final Validator validator = new Validator();
    private final Map<String, Operation> operations = new HashMap<>();

    public Calculator() {
        operations.put("+", new Addition());
        operations.put("-", new Subtraction());
        operations.put("*", new Multiplication());
        operations.put("/", new Division());
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Kalkul22222 - Введите числовое выражение: ");
        String input = scanner.nextLine();

        try {
            String result = calculator.calculate(input);
            System.out.println("Результат: " + result);
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }


    public String calculate(String input) {
        // Валидация и нормализация ввода
        String normalizedInput = validator.validateAndNormalizeInput(input);

        // Разделение строки на части
        String[] parts = normalizedInput.split(" ");
        String num1Str = parts[0];
        String operator = parts[1];
        String num2Str = parts[2];

        // Определение типа чисел
        NumberType type = validator.determineNumberType(num1Str, num2Str);

        // Конвертация чисел в арабские
        int num1 = converter.toArabic(num1Str, type);
        int num2 = converter.toArabic(num2Str, type);

        // Валидация диапазона чисел
        validator.validateRange(num1, num2);

        // Выполнение операции
        Operation operation = operations.get(operator);
        if (operation == null) {
            throw new IllegalArgumentException("Недопустимая операция: " + operator);
        }
        int result = operation.execute(num1, num2);

        // Конвертация результата обратно в нужный формат
        if (type == NumberType.ROMAN) {
            return converter.toRoman(result);
        } else {
            return String.valueOf(result);
        }
    }
}