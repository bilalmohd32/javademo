package excices;
import java.util.Scanner;

class Mark{
	
	int tamil;
	int english;
	int maths;
	int science;
	int social;
	
	int total=tamil+english+maths+science+social/5;
	
	
	
	
}



public class AverageMark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Mark m1=new Mark();
		
		Scanner sc=new Scanner(System.in);
	
		System.out.println("enter tamil mark");
		m1.tamil=sc.nextInt();
		
		System.out.println("enter english mark");
		m1.english=sc.nextInt();
		
		System.out.println("enter maths mark");
		m1.maths=sc.nextInt();
		
		System.out.println("enter science mark");
		
		m1.science=sc.nextInt();
		
		System.out.println("enter social mark");
		
		m1.social=sc.nextInt();
		
		
	}

}
