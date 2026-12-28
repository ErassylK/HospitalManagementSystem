public class Department {
    private String departmentsName;
    private Doctor[] doctors;
    public String getDepartmentsName(){
        return departmentsName;
    }
    public Doctor[] getDoctors(){
        return doctors.clone();
    }
    public Department(String departmentsName, Doctor[] doctors){
        this.departmentsName = departmentsName;
        this.doctors = doctors.clone();
    }
    public void displayInfo(){
        System.out.println("Department : "+ departmentsName);
        for (Doctor doctor : doctors){
            System.out.println(doctor);
        }
    }
}
