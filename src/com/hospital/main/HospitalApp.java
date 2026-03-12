package Hospital.src.com.hospital.main;

import Hospital.src.com.hospital.patient.*;
import Hospital.src.com.hospital.service.*;
import Hospital.src.com.hospital.exception.*;

import java.util.Scanner;
import java.io.IOException;

public class HospitalApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HospitalService hospitalService = new HospitalService();
        int option = 0;

        while (option != 4) {
            System.out.println("\n===== Hospital Patient Record System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
              option = scanner.nextInt();

            try {
             if (option == 1) {
                    System.out.print("Enter Patient ID: ");
                    int patientId = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Enter Patient Name: ");
                    String patientName = scanner.nextLine();
                    System.out.print("Enter Age: ");
                    int patientAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = scanner.nextLine();
                    Patient patient = new Patient(patientId, patientName, patientAge, disease);
                    hospitalService.addPatient(patient);
                    System.out.println("Patient record added.");

                } 
                else if (option == 2) {
                  hospitalService.displayPatients();

                } 
                else if (option == 3) {
                    System.out.print("Enter patient ID to search: ");
                    int id = scanner.nextInt();
                     Patient result = hospitalService.searchPatient(id);
                    result.displayPatient();

                } 
                else if (option == 4) {
                     System.out.println("Closing program...");
                    break;

                } 
                else {
                    System.out.println("Please select a valid option.");
                }

            } 
            catch (InvalidAgeException e) {
                System.out.println("Invalid age entered: " + e.getMessage());
            } 
            catch (DuplicatePatientException e) {
                System.out.println("Patient already exists: " + e.getMessage());
            } 
            catch (PatientNotFoundException e) {
                System.out.println("Patient not found: " + e.getMessage());
            } 
            catch (IOException e) {
                System.out.println("Problem while reading/writing file.");
            }
        }
        scanner.close();
    }
}