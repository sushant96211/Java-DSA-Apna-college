
import java.util.Scanner;

public class gradeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int marks;

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        marks = sc.nextInt();

        System.out.println("\n----- Student Result -----");
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A+");
        } else if (marks >= 80 && marks < 90) {
            System.out.println("Grade: A");
        } else if (marks >= 70 && marks < 80) {
            System.out.println("Grade: B");
        } else if (marks >= 60 && marks < 70) {
            System.out.println("Grade: C");
        } else if (marks >= 50 && marks < 60) {
            System.out.println("Grade: D");
        } else if (marks >= 0 && marks < 50) {
            System.out.println("Grade: Fail");
        } else {
            System.out.println("Invalid Marks!");
        }

        sc.close();
    }
}
