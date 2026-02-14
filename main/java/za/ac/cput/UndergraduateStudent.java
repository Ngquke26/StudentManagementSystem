package za.ac.cput;

public class UndergraduateStudent extends Student{
    private int creditHours;
    private double scholarshipAmount;

    public UndergraduateStudent(String studentId, String name, String email,String department,int creditHours, double scholarshipAmount){
        super(studentId, name, email, department);
        this.creditHours = creditHours;
        this.scholarshipAmount = scholarshipAmount;
    }

    @Override
    double calculateTuition() {
         double tuition = (creditHours * scholarshipAmount);
        return tuition;
    }

    @Override
    String getStudentType() {
        return "Undergraduate student";
    }

    public void displayStudentDetails(){
        System.out.println("Student ID:"+getStudentId()+"Name:"+getName()+"Email:"+getEmail()+"Department:"+getDepartment()+"Credit Hours:"+creditHours+"Scholarship amount:"+scholarshipAmount);
    }

}
