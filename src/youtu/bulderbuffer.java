package youtu;

public class bulderbuffer {

	
	public static void main(String[] args) {
	
		
		// TODO Auto-generated method stub

		
		String s="hello";
		
		s+= " machii";
	s="im billy";
	System.out.println(s);
	
	StringBuilder sb=new StringBuilder("hello");
	
	sb.append( "machii");
	
	System.out.println(sb); 

	long str=System.currentTimeMillis();
	
	for(int i=0; i<1000; i++) {
		
		sb.append(i);
		System.out.println(i);
	}
	
	
	long end=System.currentTimeMillis();
	System.out.println("time" +(end-str));
	
	
	StringBuffer sw=new StringBuffer();
	long start=System.currentTimeMillis();
	
	for(int i=0; i<1000; i++) {
		sw.append(i);
		System.out.println(i);
	}
		long time=System.currentTimeMillis();
		System.out.println("time"+(time-start));	
		
		
	
	
	}

}
