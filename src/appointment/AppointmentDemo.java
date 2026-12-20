package appointment;

import employee.WorkSchedule;
import java.util.Scanner;

public class AppointmentDemo {

    public static void main(String[] args) {

        AppointmentManager manager = new AppointmentManager();

        WorkSchedule schedule = new WorkSchedule(
                "Pazartesi", "09:00", "18:00"
        );

        manager.registerWorkSchedule("1", schedule);

        Scanner scanner = new Scanner(System.in);

        AppointmentMenu menu = new AppointmentMenu(manager, scanner);

        menu.start("C-1");
    }
}
