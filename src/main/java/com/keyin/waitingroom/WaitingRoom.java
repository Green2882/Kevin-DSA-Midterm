package com.keyin.waitingroom;

import java.util.LinkedList;
import java.util.Queue;

public class WaitingRoom {

    Queue<Patient> patientOrder = new LinkedList<>();

    public void addPatient(Patient patient){
        patientOrder.add(patient);
    }

    public Patient serveNextPatient(){
        return patientOrder.poll();
    }

    public void addEmergencyPatient(int position, Patient patient){
        LinkedList<Patient> list = (LinkedList<Patient>) patientOrder;
        if(position < 0){
            position = 0;
        }

        if(position > list.size()){
            position = list.size();
        }

        list.add(position, patient);
    }

    public void printPatientOrder(){
        for (Patient patient : patientOrder) {
            System.out.println(patient.toString());
        }
    }

    public boolean isEmpty(){
        return patientOrder.isEmpty();
    }
}
