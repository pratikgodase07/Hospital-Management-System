
package com.hms.Hospital_Management_System.DTO;

import java.time.LocalDateTime;
import java.util.List;

public class PatientAssociationsResponse {

    private String patientName;
    private PhysicianInfo physician;
    private List<AppointmentInfo> appointments;
    private List<PrescriptionInfo> prescriptions;
    private List<StayInfo> stays;
    private List<ProcedureInfo> procedures;

    public PatientAssociationsResponse(
            String patientName,
            PhysicianInfo physician,
            List<AppointmentInfo> appointments,
            List<PrescriptionInfo> prescriptions,
            List<StayInfo> stays,
            List<ProcedureInfo> procedures) {

        this.patientName = patientName;
        this.physician = physician;
        this.appointments = appointments;
        this.prescriptions = prescriptions;
        this.stays = stays;
        this.procedures = procedures;
    }

    public String getPatientName() {
        return patientName;
    }

    public PhysicianInfo getPhysician() {
        return physician;
    }

    public List<AppointmentInfo> getAppointments() {
        return appointments;
    }

    public List<PrescriptionInfo> getPrescriptions() {
        return prescriptions;
    }

    public List<StayInfo> getStays() {
        return stays;
    }

    public List<ProcedureInfo> getProcedures() {
        return procedures;
    }

    public static class PhysicianInfo {

        private String name;
        private String position;

        public PhysicianInfo(String name, String position) {
            this.name = name;
            this.position = position;
        }

        public String getName() {
            return name;
        }

        public String getPosition() {
            return position;
        }
    }

    public static class AppointmentInfo {

        private LocalDateTime start;
        private LocalDateTime end;
        private String physicianName;
        private String nurseName;
        private String examinationRoom;

        public AppointmentInfo(
                LocalDateTime start,
                LocalDateTime end,
                String physicianName,
                String nurseName,
                String examinationRoom) {

            this.start = start;
            this.end = end;
            this.physicianName = physicianName;
            this.nurseName = nurseName;
            this.examinationRoom = examinationRoom;
        }

        public LocalDateTime getStart() {
            return start;
        }

        public LocalDateTime getEnd() {
            return end;
        }

        public String getPhysicianName() {
            return physicianName;
        }

        public String getNurseName() {
            return nurseName;
        }

        public String getExaminationRoom() {
            return examinationRoom;
        }
    }

    public static class PrescriptionInfo {

        private String medicationName;
        private String brand;
        private String dose;
        private LocalDateTime date;
        private String physicianName;

        public PrescriptionInfo(
                String medicationName,
                String brand,
                String dose,
                LocalDateTime date,
                String physicianName) {

            this.medicationName = medicationName;
            this.brand = brand;
            this.dose = dose;
            this.date = date;
            this.physicianName = physicianName;
        }

        public String getMedicationName() {
            return medicationName;
        }

        public String getBrand() {
            return brand;
        }

        public String getDose() {
            return dose;
        }

        public LocalDateTime getDate() {
            return date;
        }

        public String getPhysicianName() {
            return physicianName;
        }
    }

    public static class StayInfo {

        private LocalDateTime stayStart;
        private LocalDateTime stayEnd;
        private int roomNumber;
        private String roomType;

        public StayInfo(
                LocalDateTime stayStart,
                LocalDateTime stayEnd,
                int roomNumber,
                String roomType) {

            this.stayStart = stayStart;
            this.stayEnd = stayEnd;
            this.roomNumber = roomNumber;
            this.roomType = roomType;
        }

        public LocalDateTime getStayStart() {
            return stayStart;
        }

        public LocalDateTime getStayEnd() {
            return stayEnd;
        }

        public int getRoomNumber() {
            return roomNumber;
        }

        public String getRoomType() {
            return roomType;
        }
    }

    public static class ProcedureInfo {

        private String procedureName;
        private LocalDateTime dateUndergoes;
        private String physicianName;
        private String nurseName;

        public ProcedureInfo(
                String procedureName,
                LocalDateTime dateUndergoes,
                String physicianName,
                String nurseName) {

            this.procedureName = procedureName;
            this.dateUndergoes = dateUndergoes;
            this.physicianName = physicianName;
            this.nurseName = nurseName;
        }

        public String getProcedureName() {
            return procedureName;
        }

        public LocalDateTime getDateUndergoes() {
            return dateUndergoes;
        }

        public String getPhysicianName() {
            return physicianName;
        }

        public String getNurseName() {
            return nurseName;
        }
    }
}
