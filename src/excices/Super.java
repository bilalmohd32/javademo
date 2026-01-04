package excices;


class Person{
	
	String name;
	
	Person(String name){
		this.name=name;
		
	}
	}

class Employ extends Person{
	
	Employ(String name){
		
		super(name);
	}
	
}
public class Super {


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Employ e1=new Employ("billy");
	// traing class public method
	Training.billy();
	
	}

}
