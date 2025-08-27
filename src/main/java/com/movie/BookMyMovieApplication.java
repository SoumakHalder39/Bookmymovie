package com.movie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BookMyMovieApplication {

	public static void main(String[] args) {
		ApplicationContext container=SpringApplication.run(BookMyMovieApplication.class, args);
		Main m=container.getBean(Main.class);
		m.start();
		
	}

}
