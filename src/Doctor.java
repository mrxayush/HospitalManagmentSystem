import java.util.*;
import java.util.function.*;

public record Doctor(int id, String name, String specialization, int fee) {
    static final List<Doctor> doctors = List.of(
        new Doctor(101, "Dr. Amit", "Cardiologist", 800),
        new Doctor(102, "Dr. Priya", "Dermatologist", 600),
        new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
        new Doctor(104, "Dr. Neha", "Dentist", 500),
        new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    static void display() {
        Supplier<List<Doctor>> supplier = () -> doctors;
        Consumer<Doctor> consumer = System.out::println;
        supplier.get().forEach(consumer);
    }

    static void search(String spec) {
        var result = doctors.stream()
                .filter(d -> d.specialization().equalsIgnoreCase(spec)).toList();
        if (result.isEmpty()) System.out.println("Doctor not found");
        else result.forEach(System.out::println);
    }

    static void filter() {
        Predicate<Doctor> condition = d -> d.fee() > 600;
        doctors.stream().filter(condition).forEach(System.out::println);
    }

    static void sort() {
        doctors.stream().sorted(Comparator.comparingInt(Doctor::fee))
                .forEach(System.out::println);
    }

    static Optional<Doctor> find(int id) {
        return doctors.stream().filter(d -> d.id() == id).findFirst();
    }
}
