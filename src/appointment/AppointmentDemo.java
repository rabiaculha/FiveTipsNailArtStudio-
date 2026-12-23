package appointment;

import employee.WorkSchedule;
import employee.Employee;
import service.Manicure;
import service.Pedicure;
import service.GelPolish;
import service.NailArt;
import service.NailExtension;
import java.util.Scanner;

public class AppointmentDemo {

    public static void main(String[] args) {

        AppointmentManager manager = new AppointmentManager();

        manager.getEmployeeManager().addEmployee(new Employee(1, "Ayşe Kaya", "", ""));
        manager.getServiceManager().addService(new Manicure(1, 500, 45));
        manager.getServiceManager().addService(new Pedicure(2, 600, 50));
        manager.getServiceManager().addService(new GelPolish(3, 700, 60));
        manager.getServiceManager().addService(new NailArt(4, 300, 30));
        manager.getServiceManager().addService(new NailExtension(5, 1200, 60));
        WorkSchedule schedule = new WorkSchedule(
                "Pazartesi", "09:00", "18:00"
        );

        manager.registerWorkSchedule("1", schedule);

        Scanner scanner = new Scanner(System.in);

        AppointmentMenu menu = new AppointmentMenu(manager, scanner);

        menu.start("C-1");
    }
}
