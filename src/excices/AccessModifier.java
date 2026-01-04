package excices;

class Person1{
	
	public String name="bilal";
    private int age=22;
    protected String city="Tirunelveli";
    String cource="java full stack";
    
    private void age() {
    	System.out.println("age="+age);
    }
    
    public void details() {
    	System.out.println("name="+ name);
    
    age();
    }
}

class person2{
	
	private String str="hello";
	
	private int age=213;

    private void hello(){
    	
    	System.out.println(str);
    	System.out.println(age);
    }
    
    public void display() {
    	hello();
    }
}


public class AccessModifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Person1 p1=new Person1();
		p1.details();
		System.out.println(p1.city);
		System.out.println(p1.cource);
		person2 p2=new person2();
		p2.display();
		
		
	}

}
