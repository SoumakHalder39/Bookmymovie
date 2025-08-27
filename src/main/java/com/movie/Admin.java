package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.entity.Movie;
import com.movie.serviceImpl.MovieDAO;

@Component
public class Admin {
	@Autowired
	private MovieDAO mdao;
	@Autowired
	private Movie m;
	public void adminops() {
	Scanner sc=new Scanner(System.in);
	int choice;
	System.out.println("Enter AdminID:");
	String id=sc.nextLine();
	System.out.println("Enter Password:");
	String pass=sc.nextLine();
	boolean flag=true;
	
	  if(id.equals("Admin") && pass.equals("Password")) {
		while(flag) {
		System.out.println("------------------\nWelcome Admin\n------------------");
		System.out.println("1.Add a new Movie");
		System.out.println("2.Exit");
		
		try {
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
				case 1:{
				   int t_no = 0;
				   System.out.println("Enter the  movie name:");
				   String name=sc.nextLine();
				   System.out.println("Enter the  available tickets:");
				   try {
					   t_no=sc.nextInt();
					   sc.nextLine();
				   }catch(Exception e) {
					   sc.nextLine();
					   System.out.println("Please enter number");
				   }
				   m.setName(name);
				   m.setTickets(t_no);
				   mdao.addMovie(m);

			       };
				 break;
				case 2:System.out.println("thank you admin");
					flag=false;
					break;
				default:System.out.println("Wrong input");
			}
		}catch(Exception e) {
			sc.nextLine();
			System.out.println("Please choose between 1 & 2");
		}

		}
	  }else {
		 
		System.out.println("Wrong Admin's Input Credentials");
	 }
	
}
}
