package excices;

class A1{
	
	A1(){
		System.out.println("cons frm A");
	}
	A1(String name){
		
		System.out.println(name); 
	}
	void hello() {
		System.out.println("hello");
	}
}

class B1 extends A1{
	
	
	
	B1(){
		
       super("hello from para");
       
      
		
		System.out.println("cons frm B");
	}
	
	void hi() {
		System.out.println("hi"); 
		
		//hello();
	}
}

class C1 extends A1{
	
	C1(){
		super();
		System.out.println("from c cons");
	}
	
	void welcome() {
		
		System.out.println("from c method");
	}
	
}
public class Constractors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		C1 c=new C1();
		B1 b=new B1();
		b.hi();
		c.welcome();
		

		
	}

}
