package excices;

class A{
	
	
	void hello() {
		System.out.println("hello");
	}
}

class B{
	
	A obj=new A();

	public void obj() {
	System.out.println("hel");
	}
}


public class HasrelationShip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		B on=new B();
		on.obj();
	}

}
