package studentSystem;

import java.util.ArrayList;
import java.util.Scanner;

class Student{
	
	private String name;
	private int id;
	private int age;
	private String course;
	private int mark;
	
	
	Student(String name, int id, int age, String course, int mark){
		
		this.name = name;
		this.id = id;
		this.age = age;
		this.course = course;
		this.mark = mark;
		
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
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getMark() {
		return mark;
	}
	public void setMark(int mark) {
		this.mark = mark;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", age=" + age + ", course=" + course + ", mark=" + mark + "]";
	}
	
	
	
	
}


class ManageStudent{
	
	Scanner sc = new Scanner(System.in);

	
	ArrayList<Student> arr;
	
	public ManageStudent() {
		arr = new ArrayList<Student>();
	}
	
	public void studentWork() {
		int choice;
	do {
		
		System.out.println("===== Student Record System =====");
		System.out.println("1. Add Student");
		System.out.println("2. View Students");
		System.out.println("3. Search Student");
		System.out.println("4. Update Student");
		System.out.println("5. Delete Student");
		System.out.println("6. Count Students");
		System.out.println("7. Topper Student");
		System.out.println("0. Exit");
		
		System.out.println("Enter your choice");
		choice = sc.nextInt();	
				
		switch(choice) {
		
		case 1:
			
			System.out.println("enter name");
			String name = sc.next();
			
			System.out.println("enter id");
			int id = sc.nextInt();
			
			System.out.println("enter age");
			int age  = sc.nextInt();
			
			System.out.println("enter course");
			String cour = sc.next();
			
			System.out.println("enter mark");
			int mark = sc.nextInt();
			
			Student std = new Student(name, id, age, cour, mark);
			
			addStudent(std);
		
			break;
			
			
		case 2:
			displayStudent();
			
			break;
			
		case 3:
			System.out.println("enter search id");
			int sId = sc.nextInt();
			
			searchStudent(sId);
			break;
			
		case 4:
			System.out.println("enter update id");
			int uId = sc.nextInt();
			
			updateStudent(uId);
			break;
			
		case 5:
			System.out.println("enter delete id");
			int dId = sc.nextInt();
			
			deleteStudent(dId);
			break;
			
		case 6:
			countStudent();
			break;
			
			
		case 7:
			topperStudent();
			break;
			
		case 0:
			System.exit(0);
			break;
			
			default:
				System.out.println("Enter valid option");
			break;
			
		}
		
	
			
				
		
	}while(choice != 0);
	
	}



	public void addStudent(Student std) {
		
		arr.add(std);
		System.out.println("student added");
	}	
	
	public void displayStudent() {

		for(Student st : arr) {
			
			System.out.println(st);
		}
	
	}

	


	public void searchStudent(int id) {

		Student stu = null;
		
		for(Student st1 : arr) {
			
			if(st1.getId() == id) {
				
				stu = st1;
				break;
				
			}
			
		}
		
		if(stu != null) {
		System.out.println(stu);
		}
		else {
			
			System.out.println("entr valid id");
		}
	}
	
	


	public void updateStudent(int id) {

		Student stu = null;
		
		for(Student st1 : arr) {
			
			if(st1.getId() == id) {
				
				stu = st1;
				break;
				
			}
			
		}
		
		if(stu != null) {
			
			System.out.println("enter update name");
			String name = sc.next();
	
			System.out.println("enter update age");
			int age  = sc.nextInt();
			
			System.out.println("enter update course");
			String cour = sc.next();
			
			System.out.println("enter update mark");
			int mark = sc.nextInt();
			
			stu.setName(name);
			stu.setAge(age);
			stu.setCourse(cour);
			stu.setMark(mark);
			
			System.out.println("data update");
		}
		
	}
	
	
	public void deleteStudent(int id) {
		
	Student stu = null;
		
		for(Student st1 : arr) {
			
			if(st1.getId() == id) {
				
				stu = st1;
				break;
				
			}
			
		}
		
		if(stu != null) {
			
			arr.remove(stu);
			
		}
		
	}
	
	public void countStudent() {
		
		System.out.println("Total student "+arr.size());
		
	}
	
	public void topperStudent() {
		
		Student std = arr.get(0);
		
		for(Student st : arr) {
			
			if(st.getMark() > std.getMark()) {
				
				std = st;
				
			}
			
		}
		System.out.println("topper mark is "+std);
		
	}
	
	
}


public class StudentDetails {
	
	public static void main(String[] args) {
		
		
		ManageStudent mg = new ManageStudent();
		mg.studentWork();
		
	}

}
