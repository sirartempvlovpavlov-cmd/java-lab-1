package lr1;

import java.util.Scanner;
import java.time.Year;

public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите возраст:");
        int age = in.nextInt();
        int birthYear = Year.now().getValue() - age;
        System.out.println("Год рождения: " + birthYear);
        in.close();
    }
}
