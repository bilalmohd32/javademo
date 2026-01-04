package Collections;

//import java.awt.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;

//import jdk.javadoc.internal.doclets.toolkit.taglets.snippet.Style.Link;

public class Stack1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack<Integer> stk=new Stack<>();
		stk.add(1);
		stk.add(2);
		stk.add(3);
		stk.pop();
		stk.push(5);
		stk.add(3);
		System.out.println(stk.pop());
		
		LinkedList<String> lin =new LinkedList<>();
		lin.add("bilal");
		lin.add("billy");
		System.out.println(lin);
		
		// set
		
		Set<Integer>set=new HashSet<>();
		
		set.add(100);
		set.add(200);
		set.add(300);
		set.add(100);
		System.out.println(set);
		
		// list
		
	//	List<String>lst=new ArrayList<>();
		
		
		
	}

}
