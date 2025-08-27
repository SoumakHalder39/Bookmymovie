package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.serviceImpl.MovieDAO;
import com.movie.serviceImpl.TicketDAO;

@Component
public class User {
	@Autowired
	private MovieDAO mdao;
	@Autowired
	private TicketDAO tdao;
	public void userOps() {
		Scanner sc=new Scanner(System.in);
		int choice;
		boolean flag=true;
		while(flag) {
		System.out.println("---------------\nWelcome User\n---------------");
		System.out.println("1. Check ticket Availablity");
		System.out.println("2. Book the Ticket");
		System.out.println("3. Exit");
		try {
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:mdao.checkAllMovie();
				break;
			case 2:System.out.println("Enter the movie name you want to book the ticket:");
				   String name=sc.nextLine();
				   name=name.toLowerCase();
				   System.out.println("Enter the number of tickets:");
				   int number;
				   try {
					   number=sc.nextInt();
					   sc.nextLine();
					   try {
					   mdao.checkMovieByNameAndCount(name, number);
					   mdao.updateMovie(name, number);
					   }catch(Exception e) {
						   System.out.println("Please enter a valid movie");
						   System.out.println(e.getMessage());
					   }
				   }catch(Exception e) {
					   sc.nextLine();
					   System.out.println("Please enter a valid number");
				   }
				
				break;
			case 3:System.out.println("Thanks You");
				flag=false;
				break;
			}
		}catch(Exception e){
			sc.nextLine();
			System.out.println("please choose 1,2 or 3");
		}
		}
	}
}
