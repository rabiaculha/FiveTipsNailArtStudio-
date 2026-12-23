package appointment;

import employee.WorkSchedule;
import employee.Employee;
import java.util.Scanner;

public class AppointmentDemo {

    public static void main(String[] args) {

        AppointmentManager manager = new AppointmentManager();

        manager.getEmployeeManager().addEmployee(new Employee(1, "Ayşe Kaya", "", ""));
        WorkSchedule schedule = new WorkSchedule(
                "Pazartesi", "09:00", "18:00"
        );

        manager.registerWorkSchedule("1", schedule);

        Scanner scanner = new Scanner(System.in);

        AppointmentMenu menu = new AppointmentMenu(manager, scanner);

        menu.start("C-1");
    }
}
