public class Division implements Operation {
    @Override
    public int execute(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Деление на ноль!");
        }
        return a / b;
    }
}
