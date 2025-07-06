package controller;

import java.util.*;
import model.Student;
import sort.*;

public class studentcontroller2 implements studentcontroller1 {
	Scanner scan = new Scanner(System.in);
	Map<Integer, Student> db = new LinkedHashMap<>();

	@Override
	public void addStudent() {
		System.out.println("Adding the Students");
		System.out.println("Enter the Student Name: ");
		String name = scan.nextLine();
		System.out.println("Enter the Student Age: ");
		int age = scan.nextInt();
		System.out.println("Enter the Student marks: ");
		double marks = scan.nextDouble();
		System.out.println("Enter the Student mail: ");
		String mail = scan.next();
		System.out.println("Enter the Student Phone number: ");
		Long phoneNum = scan.nextLong();
		System.out.println("Enter the Student Gender: ");
		String gender = scan.next();
		Student stud = new Student(name, age, mail, phoneNum, marks, gender);
		db.put(stud.getId(), stud);
		System.out.println("The student ID is "+stud.getId());
	}

	@Override
	public void countStudents() {
		System.out.println("The total no. of Students is : " + db.size());
	}

	@Override
	public void displayAllStudent() {
		System.out.println("=============Student Details=============");
		Set<Integer> set = db.keySet();
		for (Integer key : set) {
			System.out.println(db.get(key));
		}
		System.out.println();
		System.out.println("=========================================");
	}

	@Override
	public void removeStudent() {
		System.out.print("Enter the Student Id to remove : ");
		int studid = scan.nextInt();
		if (db.containsKey(studid)) {
			System.out.println(db.get(studid));
			System.out.print("Enter Confirm to remove student : ");
			String choice = scan.next();
			if (choice.toLowerCase().equals("confirm")) {
				db.remove(studid);
				System.out.println("Successfully Removed");
			} else {
				System.out.println("Student Not Found");
			}
			System.out.println();
			System.out.println("=========================================");
		}
	}

	@Override
	public void searchStudent() {
		System.out.print("Enter the Student Id to search : ");
		int studid = scan.nextInt();
		if (db.containsKey(studid)) {
			Student stud = db.get(studid);
			System.out.println(stud);
		} else {
			System.out.println("Student Not Found");
		}
		System.out.println();
		System.out.println("=========================================");
	}

	@Override
	public void sortStudents() {
		System.out.println("Student sorted in Alphabetical order of their Name:");
		TreeSet<Student> tree = new TreeSet<Student>(new sortByName());
		Set<Integer> set = db.keySet();
		for (Integer s : set) {
			tree.add(db.get(s));
		}
		for (Student st : tree) {
			System.out.println(st);
		}
		System.out.println();
		System.out.println("=========================================");
	}

	@Override
	public void updateStudentMark() {
		System.out.print("Enter the Student Id to update mark : ");
		int studid = scan.nextInt();
		if (db.containsKey(studid)) {
			Student stud = db.get(studid);
			System.out.println("Old marks: " + stud.getMarks());
			System.out.print("Enter the new marks : ");
			double marks = scan.nextDouble();
			stud.setMarks(marks);
			System.out.println("Student mark updated");
			System.out.println(stud);
		} else {
			System.out.println("Student Not Found");
		}
		System.out.println();
		System.out.println("=========================================");
	}
}
