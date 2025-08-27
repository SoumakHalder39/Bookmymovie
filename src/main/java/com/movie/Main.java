package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Main {
	@Autowired
	private Admin admin;
	@Autowired
	private User user;
	public void start() {
		boolean flag=true;
		Scanner sc=new Scanner(System.in);
	
		while(flag) {
			
			System.out.println("Welcome to BookMyMovie\n--------------------");
			System.out.println("1.Login as Admin");
			System.out.println("2.Login as User");
			System.out.println("3.Exit");
			int choice;
			try {
				choice=sc.nextInt();
				sc.nextLine();
				switch(choice) {
				case 1:admin.adminops();
						break;
				case 2:user.userOps();
						break;
				case 3:System.out.println("Thanks for choosing us");
						flag=false;
						break;
				default:System.out.println("Wrong input");
				}
			}catch(Exception e) {
				sc.nextLine();//this will clear the buffer of scanner;
				System.out.println("Please Choose 1 or 2");
			}
			
	   }
	}
}
