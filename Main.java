import java.util.Scanner;

/**
 * Головний клас для запуску програми.
 */
public class Main {
    /**
     * Точка входу в програму.
     *
     * @param args Аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість чисел Фібоначчі (N): ");
        int n = scanner.nextInt();

        FibonacciNumber[] numbers = new FibonacciNumber[n];

        System.out.print("Числа Фібоначчі: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = new FibonacciNumber(i + 1);
            System.out.print(numbers[i].getValue() + (i < n - 1 ? ", " : ""));
        }

        System.out.println("\n");
        System.out.println("Числа Фібоначчі, які можна представити у вигляді w^2 + 1:");

        boolean found = false;
        for (FibonacciNumber num : numbers) {
            if (num.isW2Plus1()) {
                long w = (long) Math.sqrt(num.getValue() - 1);
                System.out.println(num.getValue() + " = " + w + "^2 + 1");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Такі числа відсутні.");
        }

        scanner.close();
    }
}
