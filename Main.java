package com.codegnan.oop.overriding;

public class Main {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = new String("Ramu");
		String s2=new String("ramu");
		String s3=new String("Ramu");
		String s4=s1;
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println(s1.equals(s4));
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s1==s4);

	}

}
