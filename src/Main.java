import java.util.Scanner;
import java.time.*;

public class Main {
    static final Scanner sc = new Scanner(System.in);
    static final AppointmentService service = new AppointmentService();

    static String read(String message) {
        System.out.print(message);
        return sc.nextLine().strip();
    }

    static int readId(String message) {
        return Integer.parseInt(read(message));
    }

    static void bookAppointment() {
        System.out.println("========== BOOK APPOINTMENT ==========");
        int pid = readId("Enter Patient ID: ");
        int did = readId("Enter Doctor ID: ");
        if (Patient.find(pid).isEmpty() || Doctor.find(did).isEmpty()) {
            System.out.println("Invalid patient or doctor ID");
            return;
        }
        LocalDate date = LocalDate.parse(read("Enter Date (yyyy-MM-dd): "));
        LocalTime time = LocalTime.parse(read("Enter Time (HH:mm): "));
        service.showResult(service.book(pid, did, date, time));
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("""
                    =====================================
                    HOSPITAL APPOINTMENT MANAGEMENT
                    =====================================
                    1. Display All Doctors
                    2. Search Doctor By Specialization
                    3. Search Patient By ID
                    4. Book Appointment
                    5. Display All Appointments
                    6. Search Appointment By ID
                    7. Cancel Appointment
                    8. Display Today's Appointments
                    11. Exit
                    12. Filter Doctors Above Rs.600
                    13. Sort Doctors By Fee
                    """);
            try {
                int choice = readId("Enter Your Choice: ");
                switch (choice) {
                    case 1 -> Doctor.display();
                    case 2 -> {
                        String spec = read("Enter Specialization: ");
                        if (spec.isBlank()) System.out.println("Invalid specialization");
                        else Doctor.search(spec);
                    }
                    case 3 -> Patient.search(readId("Enter Patient ID: "));
                    case 4 -> bookAppointment();
                    case 5 -> service.displayAll();
                    case 6 -> service.search(readId("Enter Appointment ID: "));
                    case 7 -> service.cancel(readId("Enter Appointment ID: "));
                    case 8 -> service.today();
                    case 11 -> { System.out.println("Thank you!"); return; }
                    case 12 -> Doctor.filter();
                    case 13 -> Doctor.sort();
                    default -> System.out.println("Invalid choice");
                }
            } catch (IllegalArgumentException | DateTimeException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }
}
