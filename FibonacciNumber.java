/**
 * Клас для роботи з числами Фібоначчі.
 */
public class FibonacciNumber {
    /** Номер числа у послідовності */
    private int index;

    /** Значення числа Фібоначчі */
    private long value;

    /**
     * Конструктор класу.
     *
     * @param index Номер числа у послідовності
     */
    public FibonacciNumber(int index) {
        this.index = index;
        this.value = calculateFibonacci(index);
    }

    /**
     * Обчислює число Фібоначчі за заданим номером.
     *
     * @param n Номер числа
     * @return Значення числа Фібоначчі
     */
    private long calculateFibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1 || n == 2) return 1;
        long a = 1, b = 1;
        for (int i = 3; i <= n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }

    /**
     * Повертає номер числа.
     *
     * @return Номер числа
     */
    public int getIndex() {
        return index;
    }

    /**
     * Повертає значення числа.
     *
     * @return Значення числа Фібоначчі
     */
    public long getValue() {
        return value;
    }

    /**
     * Перевіряє, чи можна представити число у вигляді w^2 + 1.
     *
     * @return true, якщо число можна представити як w^2 + 1, інакше false
     */
    public boolean isW2Plus1() {
        long w2 = value - 1;
        long w = (long) Math.sqrt(w2);
        return w * w == w2 && w >= 0;
    }
}
