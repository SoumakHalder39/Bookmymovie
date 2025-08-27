package com.movie.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.movie.entity.Ticket;
@Repository
public interface TicketRepository extends CrudRepository<Ticket,Integer>{

}
