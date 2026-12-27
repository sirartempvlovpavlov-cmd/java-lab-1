package lr1;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите два числа:");
        int a = in.nextInt();
        int b = in.nextInt();
        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        in.close();
    }
}
