package com.movie.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.movie.entity.Movie;
@Repository
public interface MovieRepository extends CrudRepository<Movie,String> {

	
	
}
