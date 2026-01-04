package youtu;

class Const{
	
	int lenght;
	int birth;
	
	int height;
	
	Const(int l,int b,int h){
		

	 lenght=l;
	 birth=b;
      height=h;
	}
	
	int volume() {
		
		return lenght*birth*height;
	}
	
}




public class Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Const con=new Const(10,20,30);
		

		
		
		System.out.println();
		
	}

}
