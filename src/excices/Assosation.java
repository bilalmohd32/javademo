package excices;

class Student32{
	
	String name;
	int age;
	 Student32(String name, int age) {
		this.name=name;
	    this.age=age;
	 }
}

class Teacher{
	String name;
	Teacher(String name){
		this.name=name;
	}
	void  teach(Student32 s) {
		System.out.println(name+" is teacher "+s.name+" age is"+s.age);
	}
	
}
public class Assosation {
public static void main(String[] args) {
		// TODO Auto-generated method stub

	Teacher t1=new Teacher("akash");
	Student32 s32=new Student32("bilal",22);
	t1.teach(s32);
	
	}

}
