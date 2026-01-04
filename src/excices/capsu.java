package excices;

class phone{
	
	private int modelNo;
	private String brandName;
	private int price;
	
	
phone(int modelNo,String name,int price){
	
	this.brandName=brandName;
	this.modelNo=modelNo;
	this.price=price;
}




public String getbrandName() {

	return brandName;
}
public int getmodelNo() {
	return modelNo;
}
public int price() {
	return price;
}

public void setbrandName(String brandName) {
	this.brandName=brandName;
}
public void setmodelNo(int modelNo) {
	this.modelNo=modelNo;
}

public void price(int price) {
	
	this.price=price;
}
}
public class capsu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		phone ph=new phone(001,"redmi",35000);
		System.out.println(ph.getmodelNo());
		System.out.println(ph.getbrandName());
		ph.setbrandName("redmi");
		ph.setmodelNo(101);
	
		System.out.println(ph.getmodelNo());
		System.out.println(ph.getbrandName());
	}

}
