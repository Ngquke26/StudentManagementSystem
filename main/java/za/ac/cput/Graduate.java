package za.ac.cput;

import java.util.StringJoiner;

public class Graduate {
    private  String studentId;
    private String name;
    private  String email;
    private  String department;
    private  boolean researchAssistant;
    private  double stipend;

    private Graduate(Builder builder){
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.researchAssistant = researchAssistant;
        this.stipend = stipend;


    }
    @Override
    public String toString(){
        StringJoiner joiner = new StringJoiner(", ", "Graduate{","}");
        joiner.add("studentId"+studentId);
        joiner.add("name"+name);
        joiner.add("email"+email);
        joiner.add("department"+department);

        if(researchAssistant == true){
            joiner.add("research assistant"+researchAssistant);
        }
        if(stipend>0){
            joiner.add("stipend"+stipend);
        }
        return joiner.toString();
    }
    public static class Builder{
        private  String studentId;
        private  String name;
        private  String email;
        private String department;

        private  boolean researchAssistant;
        private  double stipend;

        public Builder(String studentId, String name, String email,String department){
            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.department = department;
        }
        public Builder researchAssistant(boolean researchAssistant){
            this.researchAssistant = researchAssistant;
            return this;
        }
        public Builder stipend(double stipend){
            this.stipend = stipend;
            return this;
        }
        public Graduate build() {
            return new Graduate(this);

        }
    }
}
