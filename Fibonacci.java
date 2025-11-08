import java.util.Scanner;

public class Fibonacci {
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("jumlah deret fibonacci: ");
        int n = scanner.nextInt();
        int jumlah = 0;

        System.out.print("Deret Fibonacci: ");
        for (int i = 0; i < n; i++) {
            int nilai = fibonacci(i);
            System.out.print(nilai);
            if (i < n - 1) {
                System.out.print("+");
            }
            jumlah += nilai;
        }

        System.out.println(" = " + jumlah);
    }
}
