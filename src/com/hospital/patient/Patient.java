package Hospital.src.com.hospital.patient;

public class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;

    
    public Patient(int patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }
    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int id) {
        this.patientId = id;
    }

    public String getPatientName() {
        return name;
    }
    public void setPatientName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }


    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void displayPatient() {

        System.out.println("Patient ID : " + patientId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Disease    : " + disease);

        if (age > 60) {
            if (disease != null && disease.equalsIgnoreCase("Heart Problem")) {
                System.out.println("Priority Patient - Immediate Attention Required");
            }
        }
    }
 
    public String toString() {
        return patientId + "," + name + "," + age + "," + disease;
    }
}