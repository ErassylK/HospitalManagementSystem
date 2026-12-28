public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient(){
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }
    public Patient(String name, int age, String diagnosis, double outstandingBalance){
        super(name,age);
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
        setDiagnosis(diagnosis);
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0){
            this.outstandingBalance = outstandingBalance;
        }

    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }
    public void setDiagnosis(String diagnosis){
        if (diagnosis != null && !diagnosis.isBlank()){
            this.diagnosis = diagnosis;
        }
    }
    @Override
    public boolean addCharge(double amount){
        if (isValidAmount(amount)&& Double.isFinite(outstandingBalance + amount)){
            outstandingBalance += amount;
            return true;
        }
    return false;
    }
    @Override
    public boolean payBill(double amount){ if (isValidAmount(amount)&& amount <= outstandingBalance){
        outstandingBalance -= amount;
        return true;
    }
        return false;}
    private boolean isValidAmount(double amount){
        return Double.isFinite(amount) && amount > 0;
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Balance: "+ outstandingBalance);
    }
    @Override
    public String toString(){
        return super.toString() + ", Diagnosis: " + diagnosis + ", Balance: "+ outstandingBalance;

    }
    public void testAccess(){
        System.out.println(id);
        System.out.println(getDiagnosis());
    }
    String getPatientSummary() {
        return id + ": " + getName();
    }
}
