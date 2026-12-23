package employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employee implements java.io.Serializable {

    private final List<WorkSchedule> workSchedules = new ArrayList<>();

    public List<WorkSchedule> getWorkSchedules() {
        return Collections.unmodifiableList(workSchedules);
    }

    public void removeWorkSchedule(String day) {
        // WorkSchedule normalizes the day name.
        String normalized = new WorkSchedule(day, "09:00", "18:00").getWorkDay();
        workSchedules.removeIf(schedule -> schedule.getWorkDay().equals(normalized));
    }

    public void setWorkSchedule(WorkSchedule schedule) {
        if (schedule == null) throw new IllegalArgumentException("Çalışma takvimi boş olamaz.");
        workSchedules.removeIf(existing -> existing.getWorkDay().equals(schedule.getWorkDay()));
        workSchedules.add(schedule);
    }


    private int employeeId;
    private String name;
    private String phone;
    private String email;

    // Constructor
    public Employee(int employeeId, String name,
                    String phone, String email) {
        this.employeeId = employeeId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // Getter ve Setter metotları
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void displayInfo() {
        System.out.println("Personel ID: " + employeeId);
        System.out.println("Ad Soyad: " + name);
        System.out.println("Telefon: " + phone);
        System.out.println("E-posta: " + email);
    }
    public void displayInfo(String name) {
        System.out.println("Personel Adı: " + name);
    }
}
