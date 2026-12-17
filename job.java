import java.util.Scanner;

public class job {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        String companyName = "Infosys";
        String jobRole = "Java Developer";

        System.out.println("Enter Candidate Name:");
        String name = sc.nextLine();

        System.out.println("Enter Graduation Percentage:");
        double percentage = sc. nextDouble();

        System.out.println("Enter Backlogs");
        int backlogs = sc.nextInt();

        System.out.println("Enter Graduation Year:");
        int year = sc.nextInt();

        System.out.println("\n---job Details ---");
        System.out.println("Company Name:" + name);

        System.out.println("Job Role: " + jobRole);

        System.out.println("Candidate Name:" + name);

        if(percentage >= 65&&backlogs == 0 && year == 2026) {
            System.out.println("Status: Eligible for job");
        } else {
            System.out.println("Status: Not Eligible for job");
        }

        sc.close();
        }
    }
