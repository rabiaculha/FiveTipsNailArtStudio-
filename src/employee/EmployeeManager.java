package employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    public Employee findEmployee(int employeeId) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == employeeId) return employee;
        }
        return null;
    }

    public void restoreEmployees(List<Employee> saved) {
        employees.clear();
        employees.addAll(saved);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public void addEmployee(Employee employee) {
        try {
            if (employee == null) {
                throw new IllegalArgumentException("Personel bilgisi boş olamaz.");
            }

            if (employee.getEmployeeId() <= 0 || findEmployee(employee.getEmployeeId()) != null) {
                throw new IllegalArgumentException("Personel ID pozitif ve benzersiz olmalıdır.");
            }
            employees.add(employee);
            System.out.println("Personel başarıyla eklendi.");

        } catch (IllegalArgumentException e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public void listEmployees() {
        if (employees.isEmpty()) {
            System.out.println("Henüz personel bulunmuyor.");
            return;
        }

        for (Employee employee : employees) {
            employee.displayInfo();
            System.out.println("--------------------");
        }
    }

    public void removeEmployee(int employeeId) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() == employeeId) {
                employees.remove(i);
                System.out.println("Personel başarıyla silindi.");
                return;
            }
        }

        System.out.println("Personel bulunamadı.");
    }

    public void updateEmployee(int employeeId, String name,
                               String phone, String email) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == employeeId) {
                employee.setName(name);
                employee.setPhone(phone);
                employee.setEmail(email);

                System.out.println("Personel bilgileri güncellendi.");
                return;
            }
        }

        System.out.println("Personel bulunamadı.");
    }
}
