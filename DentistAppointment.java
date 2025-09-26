package com.codegnan.oop.overriding;

import java.util.Scanner;

public class DentistAppointment extends Appointment{
	Scanner sc = new Scanner(System.in);
	String Procedure=sc.nextLine();
	public void schedule(String Procedure) {
		System.out.println("Dentist appointment scheduled for "+Procedure);
	}
	

}
