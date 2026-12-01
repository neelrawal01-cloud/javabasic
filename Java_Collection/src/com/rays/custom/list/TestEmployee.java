package com.rays.custom.list;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
public class TestEmployee {
public static void main(String[] args) {
	
	List<Employee> list = new ArrayList<Employee>();
	
	list.add(new Employee("sam",1));
	list.add(new Employee("ram",2));
	list.add(new Employee("shaym",7));
	
	Iterator<Employee> it = list.iterator();
   
	while(it.hasNext()) {
		Employee e = it.next();
		System.out.println(e.getName());
	System.out.println(e.getId());
	}



}
}
