package excices;

class Acce{
	private String name="bilal";
	
	private int age=23;
	
	private void name() {
		System.out.println("name "+name);
        System.out.println("age "+age);
	}
	void display() {
		name();
	}
	
}

public class Pvtaccessmodifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Acce a1=new Acce();
		a1.display();
	}

}
