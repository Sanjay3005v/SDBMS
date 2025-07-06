package model;

public class Student {
	private String name;
	private int id;
	private int age;
	private String mail;
	private long phoneNum;
	private double marks;
	private String gender;
	static int baseId = 100;

	public Student(String name, int age, String mail, long phoneNum, double marks, String gender) {
		this.name = name;
		this.age = age;
		this.mail = mail;
		this.phoneNum = phoneNum;
		this.marks = marks;
		this.gender = gender;
		this.id = ++baseId;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public long getPhoneNum() {
		return phoneNum;
	}

	public void setPhoneNum(long phoneNum) {
		this.phoneNum = phoneNum;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

}
