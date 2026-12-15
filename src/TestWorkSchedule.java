import employee.WorkSchedule;

public class TestWorkSchedule {

    public static void main(String[] args) {

        WorkSchedule schedule = new WorkSchedule(
                "Pazartesi",
                "09:00",
                "18:00"
        );

        schedule.displaySchedule();
    }
}
