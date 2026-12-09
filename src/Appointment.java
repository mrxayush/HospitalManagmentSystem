import java.time.*;
import java.time.format.DateTimeFormatter;

public record Appointment(int id, String patientName, String doctorName,
                          LocalDate date, LocalTime time, int fee, String status) {
    void display() {
        System.out.println("Appointment ID : " + id);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Doctor Name : " + doctorName);
        System.out.println("Appointment : " + date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println("Time : " + time.format(DateTimeFormatter.ofPattern("hh:mm a", java.util.Locale.ENGLISH)));
        System.out.println("Consultation Fee: Rs." + fee);
        System.out.println("Status : " + status);
        System.out.println();
    }
}
