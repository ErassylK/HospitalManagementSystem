import java.util.Scanner;

public class Main {

    private static Person findPerson(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Patient patient1 = new Patient("Emma", 25, "Flu", 5000);
        Patient patient2 = new Patient("James", 32, "Migraine", 12000);

        Patient patient3 = new Patient();
        patient3.setName("Olivia");
        patient3.setAge(19);
        patient3.setDiagnosis("Allergy");

        Doctor doctor1 = new Doctor("Daniel", 40, "Cardiology", 450000);
        Doctor doctor2 = new Doctor("Sophia", 35, "Neurology", 500000);

        Doctor doctor3 = new Doctor();
        doctor3.setName("Alex");
        doctor3.setAge(30);
        doctor3.setSpecialization("Therapy");
        doctor3.setSalary(350000);

        Patient[] patients = {patient1, patient2, patient3};
        Doctor[] doctors = {doctor1, doctor2, doctor3};

        Department department1 = new Department(
                "Cardiology", new Doctor[]{doctor1});

        Department department2 = new Department(
                "General Medicine", new Doctor[]{doctor2, doctor3});

        Department[] departments = {department1, department2};

        Appointment appointment1 = new Appointment(
                patient1, doctor1, "29.12.2026", "10:00", "101");

        Appointment appointment2 = new Appointment(
                patient2, doctor2, "29.12.2026", "11:00", "102");

        Appointment appointment3 = new Appointment(
                patient3, doctor3, "30.12.2026", "12:00", "103");

        Appointment[] appointments = {
                appointment1, appointment2, appointment3
        };

        Person[] people = {
                patient1, patient2, patient3,
                doctor1, doctor2, doctor3
        };

        // Polymorphism
        System.out.println("--- Polymorphism ---");

        for (Person person : people) {
            person.displayInfo();
        }

        // Package-private method
        System.out.println(patient1.getPatientSummary());

        // Association demonstration
        System.out.println("--- Before update ---");
        appointment1.displayInfo();

        doctor1.setSpecialization("Internal Medicine");

        System.out.println("--- After update ---");
        appointment1.displayInfo();

        // Console menu
        while (true) {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Display patients");
            System.out.println("2. Display doctors");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find person by ID");
            System.out.println("6. Add patient charge");
            System.out.println("7. Pay patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    for (Patient patient : patients) {
                        patient.displayInfo();
                    }
                    break;

                case 2:
                    for (Doctor doctor : doctors) {
                        doctor.displayInfo();
                    }
                    break;

                case 3:
                    for (Department department : departments) {
                        department.displayInfo();
                    }
                    break;

                case 4:
                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                    }
                    break;

                case 5:
                case 6:
                case 7:
                case 8:
                    System.out.print("Enter ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID");
                        scanner.nextLine();
                        break;
                    }

                    int id = scanner.nextInt();
                    scanner.nextLine();

                    Person person = findPerson(people, id);

                    if (person == null) {
                        System.out.println("Person not found");
                        break;
                    }

                    if (choice == 5) {
                        person.displayInfo();

                    } else if (choice == 6 || choice == 7) {

                        if (!(person instanceof Patient patient)) {
                            System.out.println("Not a patient");
                            break;
                        }

                        System.out.print("Enter amount: ");

                        if (!scanner.hasNextDouble()) {
                            System.out.println("Invalid amount");
                            scanner.nextLine();
                            break;
                        }

                        double amount = scanner.nextDouble();
                        scanner.nextLine();

                        boolean success;

                        if (choice == 6) {
                            success = patient.addCharge(amount);
                        } else {
                            success = patient.payBill(amount);
                        }

                        if (success) {
                            System.out.println("Operation successful");
                            System.out.println("Balance: "
                                    + patient.getOutstandingBalance());
                        } else {
                            System.out.println("Operation rejected");
                        }

                    } else if (choice == 8) {

                        if (!(person instanceof Doctor doctor)) {
                            System.out.println("Not a doctor");
                            break;
                        }

                        System.out.print("Enter new specialization: ");
                        String specialization = scanner.nextLine();

                        doctor.setSpecialization(specialization);

                        if (specialization.equals(doctor.getSpecialization())) {
                            System.out.println("Specialization updated");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}