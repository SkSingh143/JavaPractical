package Hospital.src.com.hospital.service;

import java.io.*;
import java.util.*;

import Hospital.src.com.hospital.patient.*;
import Hospital.src.com.hospital.exception.*;

public class HospitalService {

    private static final String FILE_NAME = "patients.txt";

    
    public void addPatient(Patient patient) throws InvalidAgeException, DuplicatePatientException, IOException {

        
        if (patient.getAge() < 0 || patient.getAge() > 120) {
            throw new InvalidAgeException("Invalid age entered: " + patient.getAge());
        }

        
        List<Patient> list = getAllPatients();
        for (Patient p : list) {
            if (p.getPatientId() == patient.getPatientId()) {
                throw new DuplicatePatientException("Patient ID already exists: " + patient.getPatientId());
            }
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));
        bw.write(patient.toString());
        bw.newLine();
        bw.close();
    }


   
    public Patient searchPatient(int id) throws PatientNotFoundException, IOException {

        List<Patient> patients = getAllPatients();

        for (Patient p : patients) {
            if (p.getPatientId() == id) {
                return p;
            }
        }

        throw new PatientNotFoundException("Patient with ID " + id + " not found.");
    }


    
    public void displayPatients() throws IOException {

        List<Patient> patients = getAllPatients();

        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient p : patients) {
            p.displayPatient();
            System.out.println("-----------------------");
        }
    }


    
    private List<Patient> getAllPatients() throws IOException {

        List<Patient> patientList = new ArrayList<>();

        File file = new File(FILE_NAME);

        
        if (!file.exists()) {
            return patientList;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts.length == 4) {
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int age = Integer.parseInt(parts[2]);
                String disease = parts[3];

                Patient p = new Patient(id, name, age, disease);
                patientList.add(p);
            }
        }

        br.close();
        return patientList;
    }
}