package com.keyin.PatientHistoryTest;

import com.keyin.history.PatientHistory;
import com.keyin.history.PatientRecord;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PatientHistoryTest {

    @Test
    public void testAddingFirstRecord() {
        PatientHistory history = new PatientHistory();

        PatientRecord record = new PatientRecord(1L, "John Doe", LocalDate.of(2026, 3, 1),
                "Flu", "Rest"
        );

        history.addRecord(record);

        assertNotNull(history.current());
        assertEquals(1L, history.current().getId());
        assertEquals("John Doe", history.current().getName());
    }

    @Test
    public void testNextRecord() {
        PatientHistory history = new PatientHistory();

        PatientRecord r1 = new PatientRecord(1L, "John", LocalDate.of(2026, 3, 1), "Flu", "Rest");
        PatientRecord r2 = new PatientRecord(2L, "Mary", LocalDate.of(2026, 3, 2), "Cold", "Meds");

        history.addRecord(r1);
        history.addRecord(r2);

        PatientRecord next = history.nextRecord();

        assertEquals(2L, next.getId());
        assertEquals("Mary", next.getName());
        assertEquals(next, history.current());
    }

    @Test
    public void testPreviousRecordStopsAtOldest() {
        PatientHistory history = new PatientHistory();

        PatientRecord r1 = new PatientRecord(1L, "John", LocalDate.of(2026, 3, 1), "Flu", "Rest");
        PatientRecord r2 = new PatientRecord(2L, "Mary", LocalDate.of(2026, 3, 2), "Cold", "Meds");

        history.addRecord(r1);
        history.addRecord(r2);

        history.nextRecord();
        PatientRecord back = history.previousRecord();
        PatientRecord oldest = history.previousRecord();

        assertEquals(1L, back.getId());
        assertEquals(1L, oldest.getId());
        assertEquals("John", history.current().getName());
    }
}