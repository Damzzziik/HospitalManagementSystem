import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Patient[] patients = new Patient[3];
        patients[0] = new Patient();
        patients[1] = new Patient("Alina" , 24 , "Migraine" , 15000.0);
        patients[2] = new Patient("Arman" , 42 , "Hypertension" , 25000.0);
        patients[0].setName("Dias");
        patients[0].setAge(19);
        patients[0].setDiagnosis("Bronchitis");
        patients[0].addCharge(12000.0);

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("Aigerim" , 35 , "Neurology" , 650000.0);
        doctors[1] = new Doctor("Timur" , 42 , "Cardiology" , 85000.0);
        doctors[2] = new Doctor();
        doctors[2].setName("Askar");
        doctors[2].setAge(38);
        doctors[2].setSpecialization("Pulmonology");
        doctors[2].setSalary(70000.0);

        Department[] departments = new Department[2];
        departments[0] = new Department("Internal Medicine",new Doctor[]{doctors[1] , doctors[2]});
        departments[1] = new Department("Neurology" , new Doctor[]{doctors[0]});

        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0] , doctors[0] , "28.12.2026" , "09:00" , "101");
        appointments[1] = new Appointment(patients[1] , doctors[1] , "28.12.2026" , "10:30" , "205");
        appointments[2] = new Appointment(patients[2] , doctors[2] , "29.12.2026" , "14:00" , "302");


        System.out.println("Before specialization change:");
        appointments[0].displayInfo();

        doctors[0].setSpecialization("Clinical Neurophysiology");

        System.out.println("After specialization change:");
        appointments[0].displayInfo();

        Person[] persons = {patients[0] , patients[1] , patients[2] , doctors[0],
        doctors[1] , doctors[2]};

        System.out.println("Polymorphism demonstration:");

        for (int i = 0; i < persons.length; i++) {
            persons[i].displayInfo();
        }

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display all patients");
            System.out.println("2. Display all doctors");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find person by ID");
            System.out.println("6. Add patient charge");
            System.out.println("7. Pay patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");
            System.out.println("Enter your choice:");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < patients.length; i++) {
                        patients[i].displayInfo();
                        System.out.println();
                    }
                    break;

                case 2:
                    for (int i = 0; i < doctors.length; i++) {
                        doctors[i].displayInfo();
                        System.out.println();
                    }
                    break;

                case 3:
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;

                case 4:
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;

                case 5: {
                    System.out.println("Enter ID of person");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID");
                        sc.next();
                        break;
                    }

                    int id = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < persons.length; i++) {
                        if (persons[i].getId() == id) {
                            persons[i].displayInfo();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("No person with this ID");
                    }
                    break;
                }

                case 6: {
                    System.out.println("Enter ID of patient");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID");
                        sc.next();
                        break;
                    }
                    int id = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < patients.length; i++) {
                        if (patients[i].getId() == id) {
                            found = true;

                            System.out.println("Enter amount");

                            if (!sc.hasNextDouble()) {
                                System.out.println("Invalid amount");
                                sc.next();
                                break;
                            }

                            double amount = sc.nextDouble();

                            if (patients[i].addCharge(amount)) {
                                System.out.println("Charge added successfully");
                                System.out.println("Balance: " +
                                        patients[i].getOutstandingBalance());
                            }
                            else {
                                System.out.println("Charge rejected");
                            }
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("No patient with this ID");
                    }
                    break;
                }

                case 7: {
                    System.out.println("Enter ID of patient");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID");
                        sc.next();
                        break;
                    }

                    int id = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < patients.length; i++) {
                        if (patients[i].getId() == id) {
                            found = true;

                            System.out.println("Enter amount");

                            if (!sc.hasNextDouble()) {
                                System.out.println("Invalid amount");
                                sc.next();
                                break;
                            }

                            double amount = sc.nextDouble();

                            if (patients[i].payBill(amount)) {
                                System.out.println("Payment successful");
                                System.out.println("Balance: " +
                                        patients[i].getOutstandingBalance());
                            }
                            else {
                                System.out.println("Payment rejected");
                            }
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("No patient with this ID");
                    }
                    break;
                }

                case 8: {
                    System.out.println("Enter ID of doctor");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid ID");
                        sc.next();
                        break;
                    }

                    int id = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < doctors.length; i++) {
                        if (doctors[i].getId() == id) {
                            found = true;

                            sc.nextLine();

                            System.out.println("Enter new specialization");
                            String specialization = sc.nextLine();

                            if (!specialization.isBlank()) {
                                doctors[i].setSpecialization(specialization);
                                System.out.println("Specialization updated");
                            }
                            else {
                                System.out.println("Invalid specialization");
                            }
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("No doctor with this ID");
                    }
                    break;
                }
                case 0:
                    System.out.println("Goodbye");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}