import java.util.Scanner;

public class HospitalManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        int patientId = 0, age = 0;
        String patientName = "", gender = "", phone = "";

        int doctorId = 0;
        String doctorName = "", specialization = "";

        int appointmentId = 0;
        String appointmentDate = "";

        String disease = "", treatment = "";

        while (true) {

            System.out.println("Hospital Management System");
            System.out.println("1. Register Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Book Appointment");
            System.out.println("4. Generate Bill");
            System.out.println("5. Add Medical History");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Patient ID: ");
                patientId = sc.nextInt();
                sc.nextLine();

                System.out.print("Patient Name: ");
                patientName = sc.nextLine();

                System.out.print("Age: ");
                age = sc.nextInt();
                sc.nextLine();

                System.out.print("Gender: ");
                gender = sc.nextLine();

                System.out.print("Phone: ");
                phone = sc.nextLine();

                System.out.println("Patient Registered Successfully!");

            }
            else if (choice == 2) {
                System.out.print("Doctor ID: ");
                doctorId = sc.nextInt();
                sc.nextLine();

                System.out.print("Doctor Name: ");
                doctorName = sc.nextLine();

                System.out.print("Specialization: ");
                specialization = sc.nextLine();

                System.out.println("Doctor Added Successfully!");

            }
            else if (choice == 3) {
                System.out.print("Appointment ID: ");
                appointmentId = sc.nextInt();
                sc.nextLine();

                System.out.print("Appointment Date: ");
                appointmentDate = sc.nextLine();

                System.out.println("Appointment Details");
                System.out.println("Appointment ID: " + appointmentId);
                System.out.println("Patient Name: " + patientName);
                System.out.println("Doctor Name: " + doctorName);
                System.out.println("Date: " + appointmentDate);

            }
            else if (choice == 4) {
                System.out.print("Doctor Fee: ");
                int doctorFee = sc.nextInt();

                System.out.print("Medicine Cost: ");
                int medicineCost = sc.nextInt();

                int total = doctorFee + medicineCost;

                System.out.println("Bill Details");
                System.out.println("Patient Name: " + patientName);
                System.out.println("Doctor Fee: Rs." + doctorFee);
                System.out.println("Medicine Cost: Rs." + medicineCost);
                System.out.println("Total Amount: Rs." + total);

            }
            else if (choice == 5) {
                System.out.print("Disease: ");
                disease = sc.nextLine();

                System.out.print("Treatment: ");
                treatment = sc.nextLine();

                System.out.println("Medical History");
                System.out.println("Patient Name: " + patientName);
                System.out.println("Disease: " + disease);
                System.out.println("Treatment: " + treatment);

            }
            else if (choice == 6) {
                System.out.println("Thank you!");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
