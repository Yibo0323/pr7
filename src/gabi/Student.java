package gabi;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class Student {

    private String name;
    private String group;
    private Calendar birthDate; // Поле для даты рождения

    public Student(String name, String group, Calendar birthDate) {
        this.name = name;
        this.group = group;
        this.birthDate = birthDate;
    }

    public String getBirthDateFormatted(String formatType) {
        Date date = birthDate.getTime();
        Locale locale = new Locale("ru");
        DateFormat df;

        switch (formatType.toLowerCase()) {
            case "short":
                df = DateFormat.getDateInstance(DateFormat.SHORT, locale);
                break;
            case "full":
                df = DateFormat.getDateInstance(DateFormat.FULL, locale);
                break;
            case "medium":
            default:
                df = DateFormat.getDateInstance(DateFormat.MEDIUM, locale);
                break;
        }

        return df.format(date);
    }

    @Override
    public String toString() {
        // 5. Используем "medium" формат по умолчанию для toString()
        return "Студент: " + name + "\n" +
                "Группа: " + group + "\n" +
                "Дата рождения (medium): " + getBirthDateFormatted("medium");
    }
}