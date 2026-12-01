package com.rays.oop.abstraction;

public class TestbussniussMan {
public static void main(String[] args) {
	RichMan r = new BusnissMan();
	r.donation();
	r.earnMoney();
	r.party();

    SocialWorker w = new BusnissMan();
    w.helpToOthers();

   }
}
