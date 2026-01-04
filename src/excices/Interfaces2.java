   package excices;

interface Atm{

	void h1();
	
}

interface raju extends Atm{
	void h1();
	void h2();
}
class inter implements raju{
	
	public void h1() {
		System.out.println("from h1 in class");
	}
	
	public void h2() {
		System.out.println("h2 from class");
	}
}


public class Interfaces2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		inter i1=new inter();
		i1.h1();
		i1.h2();
		
		
	}

}
