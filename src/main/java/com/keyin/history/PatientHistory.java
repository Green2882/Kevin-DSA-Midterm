package com.keyin.history;

import java.util.LinkedList;

public class PatientHistory {

    LinkedList<PatientRecord> records = new LinkedList<>();
    private int currentIndex = 0;

    public void addRecord(PatientRecord record){
        records.add(record);
    }

    public PatientRecord nextRecord(){
        if(currentIndex < records.size() - 1){
            currentIndex++;
        }
        return records.get(currentIndex);
    }

    public PatientRecord previousRecord(){
        if(currentIndex > 0){
            currentIndex--;
        }
        return records.get(currentIndex);
    }

    public PatientRecord newest(){
        currentIndex = records.size() - 1;
        return records.get(currentIndex);
    }

    public PatientRecord oldest(){
        currentIndex = 0;
        return records.get(currentIndex);
    }

    public PatientRecord current(){
        return records.get(currentIndex);
    }

    public void viewAllRecords(){
        for (PatientRecord record : records){
            System.out.println(record);
        }
    }
}