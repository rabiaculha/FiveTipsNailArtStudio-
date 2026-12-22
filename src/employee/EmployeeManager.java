package employee;

import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        try {
            if (employee == null) {
                throw new IllegalArgumentException("Personel bilgisi boş olamaz.");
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
