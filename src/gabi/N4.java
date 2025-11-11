package gabi;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class N4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Введите данные для создания даты ---");
        System.out.print("Год (yyyy): ");
        int year = scanner.nextInt();
        System.out.print("Месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("День (1-31): ");
        int day = scanner.nextInt();
        System.out.print("Часы (0-23): ");
        int hour = scanner.nextInt();
        System.out.print("Минуты (0-59): ");
        int minute = scanner.nextInt();

        Calendar calendar = Calendar.getInstance();

        calendar.set(year, month - 1, day, hour, minute, 0); // (Секунды ставим в 0)
        Date date = calendar.getTime(); // [cite: 443]
        SimpleDateFormat formatter = new SimpleDateFormat("dd MMMM yyyy 'в' HH:mm");

        System.out.println("\n--- Результат ---");
        System.out.println("Объект Calendar: " + formatter.format(calendar.getTime()));
        System.out.println("Объект Date:     " + formatter.format(date));
    }
}