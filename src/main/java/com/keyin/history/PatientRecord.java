package com.keyin.history;

import java.time.LocalDate;

public class PatientRecord {

    private Long id;
    private String name;
    private LocalDate visitDate;
    private String diagnosis;
    private String treatmentNotes;

    public PatientRecord(Long id, String name, LocalDate vistDate, String diagnosis, String treatmentNotes) {
        this.id = id;
        this.name = name;
        this.visitDate = vistDate;
        this.diagnosis = diagnosis;
        this.treatmentNotes = treatmentNotes;
    }

    public PatientRecord() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getVistDate() {
        return visitDate;
    }

    public void setVistDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getTreatmentNotes() {
        return treatmentNotes;
    }

    public void setTreatmentNotes(String treatmentNotes) {
        this.treatmentNotes = treatmentNotes;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", vist date=" + visitDate +
                ", diagnosis='" + diagnosis + '\'' +
                ", treatment notes='" + treatmentNotes + '\'' +
                '}';
    }
}
