package youtu;

public class Var {
	
	int val=11;
	
	
	static int val1=200;
	void disp() {
	System.out.println("hello");
	}
	int a=10;
int b=9;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Var v1=new Var();
		System.out.println(val1);
		
		val1=400;
		System.out.println(val1);
		
		
		System.out.println(++v1.a);
		
		System.out.println(v1.b++);
		System.out.println(v1.b);
		v1.disp();

	}

}
