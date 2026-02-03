public class Validator {

    public NumberType determineNumberType(String num1, String num2) {
        boolean isRoman1 = isRoman(num1);
        boolean isRoman2 = isRoman(num2);

        if (isRoman1 && isRoman2) {
            return NumberType.ROMAN;
        } else if (!isRoman1 && !isRoman2) {
            return NumberType.ARABIC;
        } else {
            throw new IllegalArgumentException("Числа должны быть одного типа (арабские или римские)");
        }
    }

    private boolean isRoman(String number) {
        return number.matches("[IVXLCDM]+"); // Simple check
    }

    public void validateRange(int num1, int num2) {
        if (num1 < 1 || num1 > 10 || num2 < 1 || num2 > 10) {
            throw new IllegalArgumentException("Числа должны быть от 1 до 10 включительно");
        }
    }

    public String validateAndNormalizeInput(String input) {

        String trimmedInput = input.trim();
        if (trimmedInput.isEmpty()) {
            throw new IllegalArgumentException("Введена пустая строка");
        }

        if (!trimmedInput.matches("^\\s*\\w+\\s*[+\\-*/]\\s*\\w+\\s*$")) {
            throw new IllegalArgumentException(
                    "Неверный формат. Используйте формат: число операция число\n" +
                            "Примеры: 3 + 5, III + II, 7 * 2, V - I"
            );
        }

        String[] parts = trimmedInput.split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Неверное количество элементов в выражении");
        }

        String num1 = parts[0].toUpperCase();
        String operator = parts[1];
        String num2 = parts[2].toUpperCase();

        if (!operator.matches("[+\\-*/]")) {
            throw new IllegalArgumentException("Недопустимый оператор: " + operator +
                    ". Используйте +, -, * или /");
        }

        return String.join(" ", num1, operator, num2); // Возвращаем нормализованную строку
    }
}