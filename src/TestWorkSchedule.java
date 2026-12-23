import employee.WorkSchedule;

public class TestWorkSchedule {
    public static void main(String[] args) {

        WorkSchedule pazartesi = new WorkSchedule("Pazartesi", "09:00", "18:00");
        WorkSchedule sali = new WorkSchedule("Salı", "09:00", "18:00");
        WorkSchedule carsamba = new WorkSchedule("Çarşamba", "09:00", "18:00");
        WorkSchedule persembe = new WorkSchedule("Perşembe", "09:00", "18:00");
        WorkSchedule cuma = new WorkSchedule("Cuma", "09:00", "18:00");
        WorkSchedule cumartesi = new WorkSchedule("Cumartesi", "09:00", "18:00");

        pazartesi.displaySchedule();
        sali.displaySchedule();
        carsamba.displaySchedule();
        persembe.displaySchedule();
        cuma.displaySchedule();
        cumartesi.displaySchedule();
    }
}