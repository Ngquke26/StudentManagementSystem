package za.ac.cput;

import java.util.StringJoiner;

public class Undergraduate {
    private  String studentId ;
    private  String name;
    private  String email;
    private  String department;
    private  int creditHours;
    private  double scholarshipAmount;

    private Undergraduate(Builder builder) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.creditHours = creditHours;
        this.scholarshipAmount = scholarshipAmount;
    }

    @Override
    public String toString() {
        StringJoiner joiner = new StringJoiner(", ", "Undergraduate{", "}");
        joiner.add("studentId" + studentId);
        joiner.add("name" + name);
        joiner.add("email" + email);
        joiner.add("department" + department);

        if (creditHours > 0) {
            joiner.add("credit hours" + creditHours);
        }
        if (scholarshipAmount > 0) {
            joiner.add("scholarship amount" + scholarshipAmount);
        }
        return joiner.toString();
    }

    public static class Builder {
        private final String studentId;
        private final String name;
        private final String email;
        private final String department;

        private int creditHours;
        private double scholarshipAmount;

        public Builder(String studentId, String name, String email, String department) {
            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.department = department;
        }

        public Builder creditHours(int creditHours) {
            this.creditHours = creditHours;
            return this;
        }

        public Builder scholarshipAmount(double scholarshipAmount) {
            this.scholarshipAmount = scholarshipAmount;
            return this;
        }

        public Undergraduate build() {
            return new Undergraduate(this);

        }
    }
}



