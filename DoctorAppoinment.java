package com.codegnan.oop.overriding;

import java.util.Scanner;

public class DoctorAppoinment extends Appointment {
	Scanner sc = new Scanner(System.in);
	String specialization=sc.nextLine();
	public void schedule(String specialization) {
		System.out.println("Doctor appointment scheduled for "+specialization);
	}
}
