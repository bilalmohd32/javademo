package excices;


class Animal01{
	
	String name;
	int age;
	void sound() {
		
		System.out.println("animal make sound");
		}
}
class Dog extends Animal01{
	String breed;
	void sound(){
		
		System.out.println("dog like bark");
			}

void fetch() {
	System.out.println("dog is fetching");
	
	
}

}

class Cat extends Animal01 {
	
	String color;
	void sound() {
		System.out.println("cat meow");
		
	}
	
	void climb() {
		
		System.out.println("cat is climbing");
	}
}


public class Animal{	
	
	public static void main(String[] args) {
		
      Dog d1=new Dog();
     d1.name="timmy";
     d1.age=2;
     d1.breed="golden";
     d1.sound();
     d1.fetch();
     
     Cat c1=new Cat();
     c1.name="billy";
     System.out.println(c1.name);
     c1.age=21;
     c1.color="white";
     c1.sound();
     c1.climb();
	
	}

}
