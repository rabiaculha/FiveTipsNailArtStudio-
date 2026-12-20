package main;

import appointment.AppointmentManager;
import auth.CustomerMenu;
import employee.WorkSchedule;

public class Main {
    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("        NAIL ART STUDIO");
        System.out.println("==============================");

        AppointmentManager manager = new AppointmentManager();
        manager.registerWorkSchedule("1", new WorkSchedule("Pazartesi", "09:00", "18:00"));

        CustomerMenu menu = new CustomerMenu(manager);
        menu.start();
    }
}
