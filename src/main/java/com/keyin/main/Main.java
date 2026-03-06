package com.keyin.main;

import com.keyin.history.PatientHistory;
import com.keyin.history.PatientRecord;
import com.keyin.waitingroom.Patient;
import com.keyin.waitingroom.WaitingRoom;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PatientHistory history = new PatientHistory();

        history.addRecord(new PatientRecord(1L,"John Doe", LocalDate.of(2026,3,1),"Flu","Rest"));
        history.addRecord(new PatientRecord(2L,"Mary Smith", LocalDate.of(2026,3,2),"Cold","Medication"));
        history.addRecord(new PatientRecord(3L,"Tom Brown", LocalDate.of(2026,3,3),"Fracture","Cast"));
        history.addRecord(new PatientRecord(4L,"Sarah White", LocalDate.of(2026,3,4),"Allergy","Antihistamines"));
        history.addRecord(new PatientRecord(5L,"James Black", LocalDate.of(2026,3,5),"Migraine","Pain relief"));
        history.addRecord(new PatientRecord(6L,"Lisa Green", LocalDate.of(2026,3,6),"Infection","Antibiotics"));
        history.addRecord(new PatientRecord(7L,"Peter Hall", LocalDate.of(2026,3,7),"Sprain","Rest"));
        history.addRecord(new PatientRecord(8L,"Anna Scott", LocalDate.of(2026,3,8),"Fever","Rest, Tylenol"));
        history.addRecord(new PatientRecord(9L,"Chris Lee", LocalDate.of(2026,3,9),"Asthma","Inhaler"));
        history.addRecord(new PatientRecord(10L,"Emma King", LocalDate.of(2026,3,10),"Checkup","Routine exam"));

        WaitingRoom waitingRoom = new WaitingRoom();

        waitingRoom.addPatient(new Patient(1L,"John Doe","Flu"));
        waitingRoom.addPatient(new Patient(2L,"Mary Smith","Headache"));
        waitingRoom.addPatient(new Patient(3L,"Tom Brown","Broken arm"));
        waitingRoom.addPatient(new Patient(4L,"Sarah White","Chest pain"));
        waitingRoom.addPatient(new Patient(5L,"James Black","Migraine"));
        waitingRoom.addPatient(new Patient(6L,"Lisa Green","Infection"));
        waitingRoom.addPatient(new Patient(7L,"Peter Hall","Sprained ankle"));
        waitingRoom.addPatient(new Patient(8L,"Anna Scott","Fever"));
        waitingRoom.addPatient(new Patient(9L,"Chris Lee","Asthma attack"));
        waitingRoom.addPatient(new Patient(10L,"Emma King","Checkup"));

        int systemChoice = -1;

        while (systemChoice != 0) {

            System.out.println("Welcome to the Doctor Office Management System");
            System.out.println("What system would you like to use?");
            System.out.println("1. Patient Record Management System");
            System.out.println("2. Waiting Room Management System");
            System.out.println("0. Exit");

            systemChoice = scanner.nextInt();
            scanner.nextLine();

            switch (systemChoice) {

                case 1:
                    int historyChoice = -1;

                    while (historyChoice != 0) {
                        System.out.println("\nPatient Record Management System");
                        System.out.println("1. Add Record");
                        System.out.println("2. View Current Record");
                        System.out.println("3. Next Record");
                        System.out.println("4. Previous Record");
                        System.out.println("5. Newest Record");
                        System.out.println("6. Oldest Record");
                        System.out.println("7. View All Records");
                        System.out.println("0. Exit");

                        historyChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (historyChoice) {

                            case 1:
                                System.out.println("Enter id:");
                                Long id = scanner.nextLong();
                                scanner.nextLine();

                                System.out.println("Enter name:");
                                String name = scanner.nextLine();

                                System.out.println("Enter diagnosis:");
                                String diagnosis = scanner.nextLine();

                                System.out.println("Enter treatment notes:");
                                String notes = scanner.nextLine();

                                history.addRecord(new PatientRecord(
                                        id,
                                        name,
                                        LocalDate.now(),
                                        diagnosis,
                                        notes
                                ));

                                System.out.println("\nAll Records:");
                                history.viewAllRecords();
                                break;

                            case 2:
                                System.out.println(history.current());
                                break;

                            case 3:
                                System.out.println(history.nextRecord());
                                break;

                            case 4:
                                System.out.println(history.previousRecord());
                                break;

                            case 5:
                                System.out.println(history.newest());
                                break;

                            case 6:
                                System.out.println(history.oldest());
                                break;

                            case 7:
                                history.viewAllRecords();
                                break;

                            case 0:
                                System.out.println("Exiting Patient Record Management System...");
                                break;

                            default:
                                System.out.println("Invalid option");
                        }
                    }
                    break;

                case 2:
                    int waitingChoice = -1;

                    while (waitingChoice != 0) {
                        System.out.println("\nWaiting Room Management System");
                        System.out.println("1. Add Patient");
                        System.out.println("2. Serve Next Patient");
                        System.out.println("3. Add Emergency Patient");
                        System.out.println("4. Print Waiting Room");
                        System.out.println("0. Exit");

                        waitingChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (waitingChoice) {

                            case 1:
                                System.out.println("Enter id:");
                                Long patientId = scanner.nextLong();
                                scanner.nextLine();

                                System.out.println("Enter name:");
                                String patientName = scanner.nextLine();

                                System.out.println("Enter reason:");
                                String reason = scanner.nextLine();

                                waitingRoom.addPatient(new Patient(patientId, patientName, reason));

                                System.out.println("\nUpdated Waiting Room:");
                                waitingRoom.printPatientOrder();
                                break;

                            case 2:
                                System.out.println("Serving: " + waitingRoom.serveNextPatient());
                                break;

                            case 3:
                                System.out.println("Enter position:");
                                int position = scanner.nextInt();
                                scanner.nextLine();

                                System.out.println("Enter id:");
                                Long eId = scanner.nextLong();
                                scanner.nextLine();

                                System.out.println("Enter name:");
                                String eName = scanner.nextLine();

                                System.out.println("Enter reason:");
                                String eReason = scanner.nextLine();

                                waitingRoom.addEmergencyPatient(position, new Patient(eId, eName, eReason));

                                System.out.println("\nUpdated Waiting Room:");
                                waitingRoom.printPatientOrder();
                                break;

                            case 4:
                                waitingRoom.printPatientOrder();
                                break;

                            case 0:
                                System.out.println("Exiting Waiting Room Management System...");
                                break;

                            default:
                                System.out.println("Invalid option");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}