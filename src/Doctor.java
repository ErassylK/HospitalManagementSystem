public class Doctor extends Person{
    private String specialization;
    private double salary;
    public Doctor(){
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }
    public Doctor(String name,int age, String specialization, double salary){
        super(name,age);
        this.specialization = "Not assigned";
        this.salary = 0.0;
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }
    public void setSpecialization(String specialization){
        if (specialization != null && !specialization.isBlank()){
            this.specialization = specialization;
        }
        else System.out.println("Invalid specialization");
    }
    public void setSalary(double salary){
        if (salary >= 0 && Double.isFinite(salary)){
            this.salary = salary;
        }
        else System.out.println("Invalid salary");
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }
    @Override
    public String toString(){
        return super.toString() + ", Specialization: "+ specialization + ", Salary: " + salary;
    }
}
