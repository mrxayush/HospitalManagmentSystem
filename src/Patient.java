import java.util.*;

public record Patient(int id, String name) {
    static final Map<Integer, Patient> patients = Map.of(
        201, new Patient(201, "Rahul"),
        202, new Patient(202, "Aman"),
        203, new Patient(203, "Priya"),
        204, new Patient(204, "Neha")
    );

    static Optional<Patient> find(int id) {
        return Optional.ofNullable(patients.get(id));
    }

    static void search(int id) {
        find(id).ifPresentOrElse(System.out::println,
                () -> System.out.println("Patient not found"));
    }
}
