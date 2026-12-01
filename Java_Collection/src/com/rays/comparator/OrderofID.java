package com.rays.comparator;
import java.util.Comparator;
public class OrderofID implements Comparator<Account> {
@Override
public int compare(Account o1, Account o2) {
	return o1.id-o2.id;
}
}
