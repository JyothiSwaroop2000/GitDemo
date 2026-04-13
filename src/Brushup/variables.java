package Brushup;


public class variables {

	    // Class-level variable (Scope)
	    static String instituteName = "Java Automation Academy";

	    public static void main(String[] args) {

	        // Variables & Data Types
	        int studentId = 101;
	        String studentName = "Ravi";
	        int[] marks = {78, 85, 69, 90, 88};

	        System.out.println("Institute: " + instituteName);
	        System.out.println("Student ID: " + studentId);
	        System.out.println("Student Name: " + studentName);

	        // Calculate total and average
	        int total = calculateTotal(marks);
	        double average = calculateAverage(total, marks.length);

	        System.out.println("Total Marks: " + total);
	        System.out.println("Average: " + average);

	        // Grade evaluation using if-else
	        evaluateGrade(average);

	        // Result status using switch
	        showResultStatus(average);
	    }

	    // Method to calculate total marks
	    public static int calculateTotal(int[] marks) {
	        int sum = 0;

	        // For loop
	        for (int mark : marks) {
	            sum += mark;
	        }
	        return sum;
	    }

	    // Method Overloading (same method name, different parameters)
	    public static double calculateAverage(int total, int subjects) {
	        return (double) total / subjects;
	    }

	    // If-Else condition
	    public static void evaluateGrade(double avg) {
	        if (avg >= 85) {
	            System.out.println("Grade: A");
	        } else if (avg >= 70) {
	            System.out.println("Grade: B");
	        } else if (avg >= 50) {
	            System.out.println("Grade: C");
	        } else {
	            System.out.println("Grade: Fail");
	        }
	    }

	    // Switch case
	    public static void showResultStatus(double avg) {
	        int status = avg >= 50 ? 1 : 0;

	        switch (status) {
	            case 1:
	                System.out.println("Result: PASS");
	                break;
	            default:
	                System.out.println("Result: FAIL");
	        }
	    }
	}

