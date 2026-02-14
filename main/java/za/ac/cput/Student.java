package za.ac.cput;

public abstract class Student {
    protected String studentId;
    protected String name;
    protected String email;
    protected String department;

    public Student(String studentId, String name, String email,String department){
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;

    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    //This is the declaration the implementation will be done on subclasses
    abstract double calculateTuition();

    abstract String getStudentType();

    public void displayStudentDetails(){
        System.out.println("Student ID:"+studentId+"Name:"+name+"Email:" +email+"Department:"+department);
    }
}
