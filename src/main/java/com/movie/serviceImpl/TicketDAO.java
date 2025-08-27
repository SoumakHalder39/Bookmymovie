package com.movie.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.Ticket;
import com.movie.repository.TicketRepository;
import com.movie.service.TicketService;
@Service
public class TicketDAO implements TicketService{
    @Autowired
   private TicketRepository tr;
    
    @Autowired
    private Ticket ticket;
	@Override
	public void bookTicket(String name, int quantity) {
		// TODO Auto-generated method stub
		ticket.setMovie(name);
		ticket.setMembers(quantity);
		tr.save(ticket);
		System.out.println("✅Ticket Booked Successfully");
		
		
	}

}
