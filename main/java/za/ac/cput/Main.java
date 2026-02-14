package za.ac.cput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
   // Student stu = new Student("12345","Athini","athini@gmail.com","IT");
    //stu.displayStudentDetails();

    Undergraduate under = new Undergraduate.Builder("2468","Amelia","amelia@gmail.com","Finance")
        .creditHours(400)
        .scholarshipAmount(50000)
            .build();
    System.out.println(under);
    //under.displayStudentDetails();

    Graduate post = new Graduate.Builder("1234","Teenage","teenager@gmail.com","Engineering")
            .researchAssistant(true)
        .stipend(50000)
                .build();

    System.out.println(post);
        //post.displayStudentDetails();


    }
}