package com.rays.Iterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class TestIterator {
public static void main(String[] args) {
	List list =  new ArrayList();
	list.add("ram");
	list.add("sham");
	list.add("man");
	list.add("rohan");
 System.out.println(list);
 System.out.println("-----");
 Iterator it = list.iterator();
 list.add("mohan"); // throws the concurrentcastexception calls fail fast means you can't add after iterator interface is created
while(it.hasNext()) {
	Object o = it.next();
	System.out.println(o);
   if(o.equals("man")) {
	   it.remove();
   }
}
System.out.println("-----");
System.out.println(list);

}
}
