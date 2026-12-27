public class Doctor extends Person{
    private String specialization = "Not assigned";
    private double salary = 0.0;

    public Doctor(){
        super();
    }
    public Doctor(String name, int age , String specialization , double salary){
        super(name,age);
        setSpecialization(specialization);
        setSalary(salary);
    }
    public String getSpecialization(){
        return specialization;
    }

    public double getSalary(){
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (specialization!=null && !specialization.isBlank()){
            this.specialization = specialization;
        }
    }

    public void setSalary(double salary) {
        if (Double.isFinite(salary) && salary>=0){
            this.salary = salary;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: "+specialization);
        System.out.println("Salary: "+salary);
    }
    @Override
    public String toString(){
        return super.toString() + " " + "Specialization: " +
                specialization + " " + "Salary: " + salary;
    }
}
