package com.movie.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.Movie;
import com.movie.repository.MovieRepository;
import com.movie.service.MovieService;
@Service
public class MovieDAO implements MovieService{
	@Autowired
	private MovieRepository mr;
	@Autowired
	private TicketDAO tdao;
	@Override
	public void addMovie(Movie m) {
		mr.save(m);
	}
	@Override
	public void checkAllMovie() {
		// TODO Auto-generated method stub
		List<Movie> movies=(List<Movie>) mr.findAll();
		for(Movie m:movies) {
			if(m.getTickets()>0) {
				System.out.println("["+"Movie name:"+m.getName()+",Available tickets:"+m.getTickets()/2+"]");
			}
			
		}
		
	}

	@Override
	public void checkMovieByNameAndCount(String name, int number) throws  IllegalArgumentException{
		// TODO Auto-generated method stub
		Optional<Movie> m1=mr.findById(name);
		if(m1.get().getName()!=null && m1.get().getTickets()/2>=number ) {
			tdao.bookTicket(name, number);
		}else {
			
			throw new IllegalArgumentException("Ticktes are unavailable");
		}
	}
	
	
	
	@Override
	public void updateMovie(String moviename,int number) {
		Optional<Movie> m=mr.findById(moviename);
		int previous=m.get().getTickets();
		int newtickets=previous-number;
		m.get().setTickets(newtickets);
		mr.save(m.get());
	}

}
