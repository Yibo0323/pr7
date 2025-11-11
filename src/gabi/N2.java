package gabi;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class N2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calendar currentDate = Calendar.getInstance();
        System.out.println("--- Введите дату для сравнения ---");
        System.out.print("Введите Год (yyyy): ");
        int year = scanner.nextInt();
        System.out.print("Введите Месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Введите День (1-31): ");
        int day = scanner.nextInt();
        Calendar userDate = Calendar.getInstance();
        userDate.set(year, month - 1, day);

        SimpleDateFormat formatter = new SimpleDateFormat("dd MMMM yyyy");
        String currentDateStr = formatter.format(currentDate.getTime());
        String userDateStr = formatter.format(userDate.getTime());

        System.out.println("-----------------------------------");
        System.out.println("Текущая дата: " + currentDateStr);
        System.out.println("Введенная дата: " + userDateStr);
        System.out.println("-----------------------------------");
        int comparison = userDate.compareTo(currentDate);

        if (comparison < 0) {
            System.out.println("Результат: Введенная дата раньше, чем текущая.");
        } else if (comparison > 0) {
            System.out.println("Результат: Введенная дата позже, чем текущая.");
        } else {
            System.out.println("Результат: Введенная дата совпадает с текущей.");
        }

    }
}