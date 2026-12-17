
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int GraduationYear =  sc.nextInt();
        
        
        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear);

       Job job = new job("Infosys", "Java Developer", 65.0, 0 ,2026);


       
      System.out.println("==============================");
      System.out.println("PLACEMENT ELIGIBILITY RESULT");
      System.out.println("===============================");
      System.out.println();

        System.out.println("Candidate Name: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role:: " + job.getRole());
        System.out.println();
        
        EligibilityChecker e = new Eligibilitychecker();
        boolean eligible = e.evaluate(candidate, job);

        System.out.println("Final Result  : " + (eligible ? "ELIGIBLE: "NOT ELIGIBLE));
        System.out.println("===================================")


        sc.close();
    }
}

