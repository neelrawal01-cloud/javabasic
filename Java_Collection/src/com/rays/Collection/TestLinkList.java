package com.rays.Collection;
import java.util.List;
import java.util.LinkedList;
public class TestLinkList {
public static void main(String[] args) {
	
	LinkedList list = new LinkedList();

    list.add("Mohan");
	list.add(35);
	list.add("Mohan");
	list.add(true);
	list.add(true);
	list.add(24);

	System.out.println(list.subList(1, 3));
	System.out.println(list.get(2));
	System.out.println(list);
	System.out.println("-------");

	for (int i = 0; i < list.size(); i++) {
		if (list.get(i).equals("Mohan")) {

			System.out.println(i);
		}

	}
	list.remove(2);
	System.out.println(list);
	System.out.println(list.indexOf(true));
	System.out.println(list.lastIndexOf(true));
    
	 
    


}
}
