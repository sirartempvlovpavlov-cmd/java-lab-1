package lr1;

import java.util.Scanner;
import java.time.Year;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите год рождения:");
        int birthYear = in.nextInt();
        int age = Year.now().getValue() - birthYear;
        System.out.println("Возраст: " + age);
        in.close();
    }
}
