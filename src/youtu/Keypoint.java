package youtu;

class A{
	
	int a=10;
	int b=20;
	
}

class B extends A {
	
	int  a=20;
	int b=113;
	
}




public class Keypoint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		B obj=new B();
		
        System.out.println(obj.a);
        System.out.println(obj.b);
		
		
		
	}

}
