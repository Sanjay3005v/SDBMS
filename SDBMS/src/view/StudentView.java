package view;

import controller.*;
import java.util.Scanner;

public class StudentView {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		studentcontroller1 s = new studentcontroller2();
		System.out.println("Welcome to the Student Database");
		while (true) {
			int choice;
			System.out.println("Enter the option");
			System.out.println("1 . Add Student");
			System.out.println("2 . Search Student");
			System.out.println("3 . Display All Students");
			System.out.println("4 . Remove Student");
			System.out.println("5 . Count Students");
			System.out.println("6 . Sort Students");
			System.out.println("7 . Update Student Mark");
			try {
				choice = scan.nextInt();
			} catch (Exception e) {
				System.out.println("Invalid input. Please enter a number.");
				scan.next();
				continue;
			}
			switch (choice) {
			case 1: {
				s.addStudent();
				break;
			}
			case 2: {
				s.searchStudent();
				break;
			}
			case 3: {
				s.displayAllStudent();
				break;
			}
			case 4: {
				s.removeStudent();
				break;
			}
			case 5: {
				s.countStudents();
				break;
			}
			case 6: {
				s.sortStudents();
				break;
			}
			case 7: {
				s.updateStudentMark();
				break;
			}
			
			}
			int ch;
			try {
				
				System.out.println("Enter 1 to continue ");
				System.out.println("Enter any other key to exit");
				ch = scan.nextInt();
			} catch (Exception e) {
				scan.next();
				ch = 0;
			}
			if (ch == 1) {
				System.out.println("Exiting the Student Database");
				break;
			}
		}
		scan.close();
	}
}
