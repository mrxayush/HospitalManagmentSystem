import java.util.*;
import java.time.*;
import java.util.function.Function;

public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();
    private int nextId = 5001;

    sealed interface BookingResult permits Success, Failure {}
    record Success(Appointment appointment) implements BookingResult {}
    record Failure(String message) implements BookingResult {}

    BookingResult book(int pid, int did, LocalDate date, LocalTime time) {
        Optional<Patient> patient = Patient.find(pid);
        Optional<Doctor> doctor = Doctor.find(did);
        if (patient.isEmpty()) return new Failure("Invalid patient ID");
        if (doctor.isEmpty()) return new Failure("Invalid doctor ID");

        Doctor d = doctor.get();
        boolean duplicate = appointments.stream().anyMatch(a ->
                a.doctorName().equals(d.name()) && a.date().equals(date)
                && a.time().equals(time) && a.status().equals("BOOKED"));
        if (duplicate) return new Failure("Slot already booked!");

        Function<Doctor, Integer> fee = Doctor::fee;
        Appointment a = new Appointment(nextId++, patient.get().name(),
                d.name(), date, time, fee.apply(d), "BOOKED");
        appointments.add(a);
        return new Success(a);
    }

    void showResult(BookingResult result) {
        String message = switch (result) {
            case Success s -> {
                System.out.println("========== CONFIRMATION ==========");
                s.appointment().display();
                yield "Appointment booked successfully!";
            }
            case Failure f -> f.message();
        };
        System.out.println(message);
    }

    void displayAll() {
        if (appointments.isEmpty()) System.out.println("No appointments found");
        else appointments.forEach(Appointment::display);
    }

    void search(int id) {
        appointments.stream().filter(a -> a.id() == id).findFirst()
                .ifPresentOrElse(Appointment::display,
                        () -> System.out.println("Appointment not found"));
    }

    void cancel(int id) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            if (a.id() == id) {
                if (a.status().equals("CANCELLED")) {
                    System.out.println("Already cancelled");
                    return;
                }
                appointments.set(i, new Appointment(a.id(), a.patientName(),
                        a.doctorName(), a.date(), a.time(), a.fee(), "CANCELLED"));
                System.out.println("Appointment cancelled");
                return;
            }
        }
        System.out.println("Appointment not found");
    }

    void today() {
        var result = appointments.stream().filter(a -> a.date().equals(LocalDate.now())).toList();
        if (result.isEmpty()) System.out.println("No appointments today");
        else result.forEach(Appointment::display);
    }
}
