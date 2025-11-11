package gabi;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class N1 {
    public static void main(String[] args) {
        String developerLastName = "Тарасов";
        Calendar calendar = Calendar.getInstance();
        calendar.set(2025, Calendar.NOVEMBER, 6, 19, 24, 0);
        Date dateReceived = calendar.getTime();
        Date dateSubmitted = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("dd MMMM yyyy, HH:mm:ss");
        System.out.println("Фамилия разработчика: " + developerLastName);
        System.out.println("Дата и время получения: " + formatter.format(dateReceived));
        System.out.println("Дата и время сдачи:   " + formatter.format(dateSubmitted));
    }
}