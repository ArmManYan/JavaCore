package enums;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a day of the week: ");
        String response = scanner.nextLine().toUpperCase();



        try {
            Day day = Day.valueOf(response); // day is an object
            System.out.println(day);
            System.out.println(day.getDayNum());


            switch (day) { // variant 1
                case MONDAY,
                     TUESDAY,
                     WEDNESDAY,
                     THURSDAY,
                     FRIDAY -> System.out.println("it is a weekday");
                case SATURDAY,
                     SUNDAY -> System.out.println("it is a weekend");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Please! enter valide day");
        }
        scanner.close();
    }
}
