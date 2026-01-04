package overloading;

public class CallByValue {

	static void increment(int a) {
		a++;
		a++;
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=10;
		increment(a );
		System.out.println(a);
		
	}

}
