package gabi;

import java.util.Calendar;

public class N3 {
    public static void main(String[] args) {
        Calendar studentBirthDate = Calendar.getInstance();
        studentBirthDate.set(2004, Calendar.NOVEMBER, 28);
        Student student = new Student("Тарасов Артем", "Лучшая группа УИБО-03-23", studentBirthDate);
        System.out.println("--- Вывод toString() ---");
        System.out.println(student);
        System.out.println("\n--- Отдельные форматы ---");
        System.out.println("SHORT: " + student.getBirthDateFormatted("short"));
        System.out.println("MEDIUM: " + student.getBirthDateFormatted("medium"));
        System.out.println("FULL: " + student.getBirthDateFormatted("full"));
    }
}