import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Grade: ");
            int mark = sc.nextInt();
            sc.nextLine();

            studentNames.add(name);
            studentMarks.add(mark);
        }

        int total = 0;
        int highest = studentMarks.get(0);
        int lowest = studentMarks.get(0);

        for(int mark : studentMarks) {

            total += mark;

            if(mark > highest)
                highest = mark;

            if(mark < lowest)
                lowest = mark;
        }

        double average = (double) total / n;

        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-20s %-10s\n", "Student Name", "Grade");

        for(int i = 0; i < n; i++) {
            System.out.printf("%-20s %-10d\n",
                    studentNames.get(i),
                    studentMarks.get(i));
        }

        System.out.println("-------------------------------------");
        System.out.printf("Average Grade : %.2f\n", average);
        System.out.println("Highest Grade : " + highest);
        System.out.println("Lowest Grade  : " + lowest);

        sc.close();
    }
}