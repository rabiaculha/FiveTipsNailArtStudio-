
package main;

import employee.Employee;
import employee.EmployeeManager;

public class TestEmployeeManager {

    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();

        Employee employee1 = new Employee(
                1, "Ayse Kaya", "05551234567", "ayse@gmail.com"
        );

        Employee employee2 = new Employee(
                2, "Zeynep Yılmaz", "05559876543", "zeynep@gmail.com"
        );

        // Personel ekleme
        manager.addEmployee(employee1);
        manager.addEmployee(employee2);
        manager.addEmployee(null);
        // Personelleri listeleme
        System.out.println("\n--- PERSONEL LİSTESİ ---");
        manager.listEmployees();

        // Personel güncelleme
        System.out.println("\n--- PERSONEL GÜNCELLEME ---");
        manager.updateEmployee(
                1, "Ayşe Kaya", "05551111111", "aysekaya@gmail.com"
        );
        System.out.println("\n--- PERSONEL SİLME ---");
        manager.removeEmployee(2);

        System.out.println("\n--- SİLME SONRASI LİSTE ---");
        manager.listEmployees();
        // Güncel listeyi gösterme
        System.out.println("\n--- GÜNCEL PERSONEL LİSTESİ ---");
        manager.listEmployees();
    }
}

