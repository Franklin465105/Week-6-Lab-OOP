package ie.atu.week6;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class StudentApp
{
    public static void main(String[] args)
    {
        int count = 0;
        Scanner input = new Scanner(System.in);
        List<Student> studentsList = new ArrayList<Student>();

        System.out.println("Please enter the number of students: ");
        int totalStudents = input.nextInt();
        input.nextLine();

        while (count < totalStudents) { // Displays the prompt the same amount of times as there are students
            System.out.print("Please enter the file name (e.g. students.txt): ");
            String fileName = input.nextLine().trim();

            System.out.print("Please enter your name: ");
            String name = input.nextLine().trim();

            System.out.print("Please enter your email: ");
            String email = input.nextLine().trim();

            System.out.print("Please enter your studentID: ");
            String studentId = input.nextLine().trim();

            try (PrintWriter out = new PrintWriter(new FileWriter(fileName, true))) {
                out.println(name);
                out.println(email);
                out.println(studentId);
                System.out.println("Saved to " + fileName);
            } catch (IOException ex) {
                System.out.println("Could not write to file: " + ex.getMessage());
            }
            count++;
        }
    }
}
