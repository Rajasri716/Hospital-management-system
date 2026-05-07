package com.hms.main;

import java.util.Scanner;
import com.hms.dao.PatientDAO;
import com.hms.model.Patient;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Disease: ");
                    String disease = sc.next();

                    Patient p = new Patient(name, age, disease);
                    dao.addPatient(p);
                    break;

                case 2:
                    dao.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    String newName = sc.next();

                    dao.updatePatient(id, newName);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int deleteId = sc.nextInt();

                    dao.deletePatient(deleteId);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}