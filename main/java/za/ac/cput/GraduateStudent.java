package za.ac.cput;

public class GraduateStudent extends Student{
    private boolean researchAssistant;
    private double stipend;

    public GraduateStudent(String studentId, String name, String email,String department,boolean researchAssistant, double Stipend){
        super(studentId, name, email, department);
        this.researchAssistant = researchAssistant;
        this.stipend = stipend;
    }

    @Override
    double calculateTuition() {
        return 0;
    }

    @Override
    String getStudentType() {
        return "Graduate student";
    }

    public void displayStudentDetails(){
        System.out.println("Student ID:"+getStudentId()+"Name:"+getName()+"Email:"+getEmail()+"Department:"+getDepartment()+"Research assistant:"+researchAssistant+"Stipend"+stipend);
    }
}
