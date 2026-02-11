import java.util.Scanner;
class CommonPrimeFibonacci extends Thread {
    int n;
    CommonPrimeFibonacci(int n) {
        this.n = n;
    }
    boolean isPrime(int num) {
        if (num <= 1)
            return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i  == 0)
                return false;
        }
        return true;
    }
    int fib(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fib(n - 1) + fib(n - 2);
    }
    boolean isFibonacci(int num) {
        int i = 0;
        while (fib(i) < num) {
            i++;
        }
        return fib(i) == num;
    }
    public void run() {
        System.out.println("Common Prime & Fibonacci numbers:");
        for (int i = 1; i <= n; i++) {
            if (isPrime(i) && isFibonacci(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // input n
        CommonPrimeFibonacci t = new CommonPrimeFibonacci(n);
        t.start(); // calls run()
        sc.close();
    }
}
