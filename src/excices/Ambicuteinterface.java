package excices;

interface X{
	void display();
//	default void display() {
//		System.out.println("A");
//	}
}
interface Y{
void display();
	//	default void display() {
//		System.out.println("b");
//	}
}

class Z implements X,Y{
	public void display() {
		
	}
//	public void display() {
//		System.out.println("resolve");
//	}
}

public class Ambicuteinterface {
public static void main(String[]args) {

	
	Z z=new Z();
	z.display();
}
}
