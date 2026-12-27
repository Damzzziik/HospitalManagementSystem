public class Patient extends Person implements Billable{
    private String diagnosis = "Not assigned";
    private double outstandingBalance = 0.0;

    public Patient(){
        super();
    }

    public Patient(String name,int age,String diagnosis , double outstandingBalance){
        super(name,age);
        setDiagnosis(diagnosis);
        setOutstandingBalance(outstandingBalance);
    }

    public String getDiagnosis(){
        return diagnosis;
    }

    public double getOutstandingBalance(){
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis){
        if (diagnosis!=null && !diagnosis.isBlank()){
            this.diagnosis = diagnosis;
        }
    }
    private void setOutstandingBalance(double outstandingBalance) {
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("ID" + id);
        System.out.println("Name: "+getName());
        System.out.println("Age: "+getAge());
        System.out.println("Diagnosis: "+diagnosis);
        System.out.println("OutstandingBalance: "+outstandingBalance);
    }

    @Override
    public String toString(){
        return super.toString() + " " + "Diagnosis: " + diagnosis +
                " " + "OutstandingBalance: " + outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount){
        if (isValidAmount(amount) && Double.isFinite(outstandingBalance+amount)) {
            outstandingBalance+=amount;
            return true;
        }
        else
        {
            return false;
        }
    }

    @Override
    public boolean payBill(double amount){
        if (isValidAmount(amount) && amount<=outstandingBalance){
            outstandingBalance-=amount;
            return true;
        }
        else
        {
            return false;
        }
    }
    private boolean isValidAmount(double amount){
        return (Double.isFinite(amount) && amount>0);
    }
    boolean hasOutstandingBalance() {
        return outstandingBalance > 0;
    }
}
