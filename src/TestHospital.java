public class TestHospital {
    public static void main(String[] args) {

        Patient patient = new Patient(
                "Test Patient", 20, "Migraine", 5000.0);

        System.out.println("Test 1: Add charge");
        System.out.println(patient.addCharge(2000));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 2: Pay bill");
        System.out.println(patient.payBill(3000));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 3: Overpayment");
        System.out.println(patient.payBill(5000));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 4: Negative amount");
        System.out.println(patient.addCharge(-1000));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 5: Zero amount");
        System.out.println(patient.addCharge(0));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 6: NaN");
        System.out.println(patient.addCharge(Double.NaN));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 7: Infinity");
        System.out.println(patient.addCharge(Double.POSITIVE_INFINITY));
        System.out.println(patient.getOutstandingBalance());

        System.out.println("Test 8: Invalid name");
        patient.setName("");
        System.out.println(patient.getName());

        System.out.println("Test 9: Invalid age");
        patient.setAge(-5);
        System.out.println(patient.getAge());

        System.out.println("Test 10: Invalid salary");
        Doctor doctor = new Doctor("Test Doctor", 35, "Neurology", 500000);
        doctor.setSalary(-1000);
        System.out.println(doctor.getSalary());

        System.out.println("Test 11: Unique IDs");
        System.out.println(patient.getId());
        System.out.println(doctor.getId());
        System.out.println(patient.getId() != doctor.getId());

        System.out.println("Test 12: Invalid constructor values");
        Patient invalidPatient = new Patient("", -5, "", -1000);
        invalidPatient.displayInfo();

        System.out.println("Test 13: Department");
        Department department = new Department(
                "Neurology", new Doctor[]{doctor});
        department.displayInfo();

        System.out.println("Test 14: Appointment");
        Appointment appointment = new Appointment(
                patient, doctor, "28.12.2026", "10:00", "101");
        appointment.displayInfo();

        System.out.println("Test 15: Update specialization");
        doctor.setSpecialization("Cardiology");
        appointment.displayInfo();

        System.out.println("Test 16: Invalid doctor constructor");
        Doctor invalidDoctor = new Doctor("", -5, "", -1000);
        invalidDoctor.displayInfo();
    }
}