import java.util.ArrayList;
import java.util.Scanner;

// Base class: Person
class Person {
    protected String name;
    protected int age;

    public void setDetails(Scanner sc) {
        System.out.print("Enter name: ");
        sc.nextLine(); // consume newline
        name = sc.nextLine();
        System.out.print("Enter age: ");
        age = sc.nextInt();
    }

    public void showDetails() {
        System.out.print("Name: " + name + ", Age: " + age);
    }
}

// Derived class: Patient
class Patient extends Person {
    private int patientID;
    private String disease;

    public Patient(int id, Scanner sc) {
        patientID = id;
        setDetails(sc);
        sc.nextLine(); // consume newline
        System.out.print("Enter disease: ");
        disease = sc.nextLine();
    }

    public void showPatient() {
        System.out.println("\nPatient ID: " + patientID);
        showDetails();
        System.out.println(", Disease: " + disease);
    }

    public int getPatientID() {
        return patientID;
    }
}

// Derived class: Doctor
class Doctor extends Person {
    private int doctorID;
    private String specialization;

    public Doctor(int id, Scanner sc) {
        doctorID = id;
        setDetails(sc);
        sc.nextLine(); // consume newline
        System.out.print("Enter specialization: ");
        specialization = sc.nextLine();
    }

    public void showDoctor() {
        System.out.println("\nDoctor ID: " + doctorID);
        showDetails();
        System.out.println(", Specialization: " + specialization);
    }

    public int getDoctorID() {
        return doctorID;
    }
}

class Appointment {
    private int appointmentID;
    private int patientID;
    private int doctorID;

    public Appointment(int aID, int pID, int dID) {
        appointmentID = aID;
        patientID = pID;
        doctorID = dID;
    }

    public void showAppointment() {
        System.out.println("Appointment ID: " + appointmentID
                + ", Patient ID: " + patientID
                + ", Doctor ID: " + doctorID);
    }
}


public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> patients = new ArrayList<>();
        ArrayList<Doctor> doctors = new ArrayList<>();
        ArrayList<Appointment> appointments = new ArrayList<>();
        int choice, idCounter = 1;

        do {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. Show Patients");
            System.out.println("5. Show Doctors");
            System.out.println("6. Show Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Patient p = new Patient(idCounter++, sc);
                    patients.add(p);
                    break;
                case 2:
                    Doctor d = new Doctor(idCounter++, sc);
                    doctors.add(d);
                    break;
                case 3:
                    if (patients.isEmpty() || doctors.isEmpty()) {
                        System.out.println("Add patients and doctors first!");
                        break;
                    }
                    System.out.print("Enter Patient ID: ");
                    int pID = sc.nextInt();
                    System.out.print("Enter Doctor ID: ");
                    int dID = sc.nextInt();
                    Appointment a = new Appointment(idCounter++, pID, dID);
                    appointments.add(a);
                    break;
                case 4:
                    for (Patient patient : patients) {
                        patient.showPatient();
                    }
                    break;
                case 5:
                    for (Doctor doctor : doctors) {
                        doctor.showDoctor();
                    }
                    break;
                case 6:
                    for (Appointment appt : appointments) {
                        appt.showAppointment();
                    }
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}
