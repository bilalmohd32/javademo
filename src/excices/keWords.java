package excices;
class Hello{
	
	int a=10;
	int b=20;
	void hello() {
		int a=11;
		int b=21;
		System.out.println(a);
		System.out.println(b);
		System.out.println(this.a);
		System.out.println(this.b);
	}
}
class Bcd extends Hello{
	
	int a=19;
	int b=900;
	void hi() {
		System.out.println(this.a);
		System.out.println(b);
	}
	
}



public class keWords {
	public static void main(String[] args) {

		
		
		Bcd obj=new Bcd();
		obj.hello();
		obj.hi();
		}
	
	
		
	}

