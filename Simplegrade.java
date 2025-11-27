import java.util.Scanner;

public class SimpleGrading {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

// Input student name

System.out.print("Enter student name: ");

String name = sc.nextLine();

// Input marks

int[] marks = new int[3];

System.out.println("Enter marks for 3 subjects (0-100):");

for (int i = 0; i < 3; i++) {

System.out.print("Subject " + (i + 1) + ": ");

marks[i] = sc.nextInt();

}

// Calculate total

int total = marks[0] + marks[1] + marks[2];

// Calculate average

double average = total / 3.0;

// Grade calculation

String grade;

if (average >= 90) grade = "A+";

else if (average >= 80) grade = "A";

else if (average >= 70) grade = "B";

else if (average >= 60) grade = "C";

else if (average >= 50) grade = "D";

else grade = "F";

// Pass/Fail

boolean pass = (marks[0] >= 40 && marks[1] >= 40 && marks[2] >= 40);

// Output

System.out.println("\n--- RESULT ---");

System.out.println("Name: " + name);

System.out.println("Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);

System.out.println("Total: " + total);

System.out.printf("Average: %.2f\n", average);

System.out.println("Grade: " + grade);

System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
