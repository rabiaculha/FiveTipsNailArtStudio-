package employee;

import java.time.LocalTime;
import java.util.List;
import java.util.Locale;

public class WorkSchedule implements java.io.Serializable {

    public static final List<String> DAYS = List.of(
            "Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar"
    );

    private String workDay;
    private String startTime;
    private String endTime;

    public WorkSchedule(String workDay, String startTime, String endTime) {
        setWorkDay(workDay);
        validateTimes(startTime, endTime);
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getWorkDay() {
        return workDay;
    }

    public void setWorkDay(String workDay) {
        if (workDay != null) {
            for (String day : DAYS) {
                if (day.toLowerCase(Locale.forLanguageTag("tr")).equals(
                        workDay.trim().toLowerCase(Locale.forLanguageTag("tr")))) {
                    this.workDay = day;
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Geçerli bir çalışma günü girin.");
    }

    private static void validateTimes(String start, String end) {
        try {
            if (!LocalTime.parse(start).isBefore(LocalTime.parse(end))) {
                throw new IllegalArgumentException("Bitiş saati başlangıçtan sonra olmalıdır.");
            }
        } catch (java.time.DateTimeException | NullPointerException e) {
            throw new IllegalArgumentException("Saatleri HH:mm biçiminde girin.");
        }
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        validateTimes(startTime, endTime);
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        validateTimes(startTime, endTime);
        this.endTime = endTime;
    }

    public void displaySchedule() {
        System.out.println("Çalışma Günü: " + workDay);
        System.out.println("Başlangıç Saati: " + startTime);
        System.out.println("Bitiş Saati: " + endTime);
    }
}