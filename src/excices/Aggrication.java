package excices;
class Student1{
	String name;
	int age;
	Student1(String name,int age ){
		
		this.name=name;
		this.age=age;
	
	}
	
	public static void display() {
		System.out.println("bilal from student");

	}
}

class department1{
	String department;
	Student1 student;
	
	department1(String department,Student1 student){

	this.department=department;
	this.student=student;
	
	}
	void disp() {
		Student1.display();
		System.out.println("depaatment"+ department);
		System.out.println("studentname"+student.name);
	}
	
}

public class Aggrication {

	public static void main(String[] args) {
		// TODO Auto-generated method 

		Student1 s1=new Student1("bilal", 22);
		
		department1 d1=new department1("cse", s1);
		System.out.println(s1.age);
		
		d1.disp();

	}

}
