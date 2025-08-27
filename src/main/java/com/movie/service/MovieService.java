package com.movie.service;

import com.movie.entity.Movie;

public interface MovieService  {
	public void addMovie(Movie m);
	public void checkAllMovie();
	public void checkMovieByNameAndCount(String name,int number );
	public void updateMovie(String moviename,int number);
}
