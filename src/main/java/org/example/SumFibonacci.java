package org.example;
import java.math.BigInteger;
import java.util.Scanner;

public class SumFibonacci {
    public static class FibonacciNumber {
        private final int index;
        private final BigInteger value;      // значення числа Фібоначчі

        public FibonacciNumber(int index, BigInteger value) {
            this.index = index;
            this.value = value;
        }
        public int getIndex() {
            return index;
        }
        public BigInteger getValue() {
            return value;
        }
        @Override
        public String toString() {
            return "F_" + index + " = " + value;
        }
    }

    public static BigInteger[] generateFib(int N) {
        if (N < 1) throw new IllegalArgumentException("N must be >= 1");
        BigInteger[] fib = new BigInteger[N + 2];
        fib[0] = BigInteger.ZERO;
        fib[1] = BigInteger.ONE;
        if (N + 1 >= 2) fib[2] = BigInteger.ONE;
        for (int i = 3; i <= N + 1; i++) {
            fib[i] = fib[i - 1].add(fib[i - 2]);
        }
        return fib;
    }

    public static BigInteger sumOfSquares(BigInteger[] fib, int N) {
        BigInteger sum = BigInteger.ZERO;
        for (int i = 1; i <= N; i++) {
            sum = sum.add(fib[i].multiply(fib[i]));
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Sum of squares of the first N Fibonacci numbers");
        int N = -1;
        if (args.length >= 1) {
            try {
                N = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Command-line argument is not a valid integer");
            }
        }
        Scanner sc = new Scanner(System.in);
        while (N < 1) {
            System.out.print("Enter a positive integer N: ");
            String line = sc.nextLine().trim();
            try {
                N = Integer.parseInt(line);
                if (N < 1) {
                    System.out.println("N must be >= 1");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
            }
        }

        BigInteger[] fib = generateFib(N);
        FibonacciNumber[] arr = new FibonacciNumber[N];
        for (int i = 1; i <= N; i++) {
            arr[i - 1] = new FibonacciNumber(i, fib[i]);
        }

        System.out.println("\nFirst \" + N + \" Fibonacci numbers:");
        for (FibonacciNumber f : arr) {
            System.out.println("  " + f);
        }

        BigInteger sumSquares = sumOfSquares(fib, N);
        System.out.println("\nSum of squares of first " + N + " Fibonacci numbers: " + sumSquares);

        BigInteger product = fib[N].multiply(fib[N + 1]);
        System.out.println("F_" + N + " * F_" + (N + 1) + " = " + product);

        if (sumSquares.equals(product)) {
            System.out.println("Verification: formula confirmed (F1² + … + FN² = F_N * F_{N+1}).");
        } else {
            System.out.println("Verification failed");
        }
        sc.close();
    }
}
