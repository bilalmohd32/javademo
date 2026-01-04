package excices;
import java.util.Scanner;



class Students{
	 int id;
	String name;
	int age;
	int std;
	String location;
	Students[]stds;
	
	public Students(int id,String name, int age, int std, String location) {
		this.id=id;
		this.name = name;
		this.age = age;
		this.std = std;
		this.location = location;
	}
	public Students() {
		
		
	}
	void student(Scanner scan) {
	
		
		int count=0;
		
		System.out.println("How many students will enter ");
		int value=scan.nextInt();
		
		for(int i=0;i<value;i++) {
			
			
			
			System.out.println("Enter student id");
			id=scan.nextInt();
			scan.nextLine();
			System.out.println("Enter student name");
			name=scan.nextLine();
			System.out.println("Enter age");
			age=scan.nextInt();
			System.out.println("Enter your std");
			std=scan.nextInt();
			scan.nextLine();
			System.out.println("Enter your location");
			location=scan.nextLine();
			Students s1=new Students(id,name,age,std,location);
			
			stds[count++]=s1;
		}
		
		
				
	}
}

public class StudentManagementSystem {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan=new Scanner(System.in);
		Students std=new Students();
		std.student(scan);
		
		
	}

}
