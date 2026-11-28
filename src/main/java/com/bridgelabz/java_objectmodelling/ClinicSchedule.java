/*
 * Medium: Model a clinic as appointments connecting existing patients and
 * clinicians. Reject overlaps for either participant before adding a booking.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.ArrayList;
import java.util.List;

public class ClinicSchedule {
    record Patient(String id) {}
    record Clinician(String id) {}
    record Appointment(Patient patient, Clinician clinician, int start, int end) {
        Appointment {
            if (start < 0 || start >= end || end > 1440) {
                throw new IllegalArgumentException("Invalid appointment time");
            }
        }
    }

    private final List<Appointment> calendar = new ArrayList<>();

    boolean book(Appointment request) {
        // The calendar holds associations without owning either participant's lifecycle.
        for (Appointment slot : calendar) {
            boolean overlaps = slot.start < request.end && request.start < slot.end;
            boolean sharesParticipant = slot.patient.equals(request.patient)
                    || slot.clinician.equals(request.clinician);
            if (overlaps && sharesParticipant) {
                return false;
            }
        }
        calendar.add(request);
        return true;
    }

    public static void main(String[] args) {
        var clinic = new ClinicSchedule();
        var mira = new Patient("P1");
        var dev = new Patient("P2");
        var first = new Clinician("C1");
        var second = new Clinician("C2");
        boolean booked = clinic.book(new Appointment(mira, first, 60, 90));
        boolean conflict = clinic.book(new Appointment(mira, second, 70, 100));
        boolean separate = clinic.book(new Appointment(dev, second, 70, 100));
        assert booked && !conflict && separate;
        System.out.println(clinic.calendar.size());
    }
}
