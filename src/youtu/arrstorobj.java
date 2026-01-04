package youtu;

class employee{
	int id;
	String name;
	String location ;
	String number;
	
	employee(int id, String name,String location,String number){
		
		this.id=id;
		this.name=name;
		this.location=location;
		this.number=number;
	}
	void empy() {
		System.out.println(id+name+location+number);
	}
	
}


public class arrstorobj {
public static void main(String []args) {
		
	employee[]emp=new employee[4];
	emp[0]=new employee(101, " bilal", " tirunelveli", " 123456789");
	emp[1]=new employee(102, " mohammeed"," chennai", " 0987654321");
	//emp[2]=new employee(103, " xyz"," abc", " 123");
	
	// access panna
	
	for(int i=0; i<=emp.length; i++) {
		emp[i].empy();
	}
	
	}
}
