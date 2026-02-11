import java.util.Scanner;

class TableThread extends Thread {
    int n;

    TableThread(int n) {
        this.n = n;
    }

    synchronized public void run() {

        // Print 1 table first
        printTable(1);

        // Print tables from n to 1
        for (int i = n; i >= 1; i--) {
            printTable(i);
        }
    }

    void printTable(int num) {
        System.out.println("Table of " + num);
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
            try {
                Thread.sleep(2000); // 2 seconds delay
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // dynamic input

        TableThread t = new TableThread(n);
        t.start();
    }
}
