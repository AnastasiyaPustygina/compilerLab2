package ru.polytech.compilerlab1;

public class Test {

    public static int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        int x = 10; // first value
        int y = 5;  /* second value
        second... */

        int result = sum(x, y);

        if (result > 10) {
            System.out.println("Greater");
        } else {
            System.out.println("Smaller or equals");
        }

        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }

        while (x > 0) {
            x--;
        }
    }
}
