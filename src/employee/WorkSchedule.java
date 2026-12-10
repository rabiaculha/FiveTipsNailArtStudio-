package employee;

public class WorkSchedule {

    private String workDay;
    private String startTime;
    private String endTime;

    public WorkSchedule(String workDay, String startTime, String endTime) {
        this.workDay = workDay;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getWorkDay() {
        return workDay;
    }

    public void setWorkDay(String workDay) {
        this.workDay = workDay;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void displaySchedule() {
        System.out.println("Çalışma Günü: " + workDay);
        System.out.println("Başlangıç Saati: " + startTime);
        System.out.println("Bitiş Saati: " + endTime);
    }
}