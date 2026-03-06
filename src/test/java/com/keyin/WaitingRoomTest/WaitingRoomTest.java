package com.keyin.WaitingRoomTest;

import com.keyin.waitingroom.Patient;
import com.keyin.waitingroom.WaitingRoom;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WaitingRoomTest {

    @Test
    public void testAddPatientAndServeNext() {
        WaitingRoom room = new WaitingRoom();

        Patient p1 = new Patient(1L, "John", "Flu");
        Patient p2 = new Patient(2L, "Mary", "Headache");

        room.addPatient(p1);
        room.addPatient(p2);

        Patient served = room.serveNextPatient();

        assertNotNull(served);
        assertEquals(1L, served.getId());
        assertEquals("John", served.getName());

        Patient next = room.serveNextPatient();
        assertEquals("Mary", next.getName());
    }

    @Test
    public void testIsEmpty() {
        WaitingRoom room = new WaitingRoom();

        assertTrue(room.isEmpty());
    }

    @Test
    public void testEmergencyInsertAtPosition() {
        WaitingRoom room = new WaitingRoom();

        Patient p1 = new Patient(1L, "John", "Flu");
        Patient p2 = new Patient(2L, "Mary", "Headache");
        Patient emergency = new Patient(3L, "Sarah", "Chest pain");

        room.addPatient(p1);
        room.addPatient(p2);

        room.addEmergencyPatient(1, emergency);

        Patient first = room.serveNextPatient();
        Patient second = room.serveNextPatient();

        assertEquals(1L, first.getId());
        assertEquals(3L, second.getId());
        assertEquals("Sarah", second.getName());
    }
}