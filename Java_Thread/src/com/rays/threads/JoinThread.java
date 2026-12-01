package com.rays.threads;

public class JoinThread extends Thread {
	String name = null;
// in which thread we put join command that thread excutes first
	public JoinThread(String name) {

		this.name = name;
}
@Override
public void run() {
	
	for(int i=1;i<=10;i++) {
		try {
			sleep(1000);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
		System.out.println(i+ "=" +name);

	}
   

}


}
