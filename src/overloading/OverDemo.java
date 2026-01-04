package overloading;

public class OverDemo {
	
	
	
	static void test() {
		
		System.out.println("thats no argument pass");
		
	}

	static void test(int a) {
		System.out.println("one argument pass");
		
	}
	
	static void test(int b,int c) {
		System.out.println("thats two argument pass");
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	test();
	test(12,5);
	test(5);
	
	}

}
