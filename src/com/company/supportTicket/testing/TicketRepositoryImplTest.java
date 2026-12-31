package com.company.supportTicket.testing;

import java.util.Optional;

import com.company.supportTicket.model.Ticket;
import com.company.supportTicket.repository.TicketRepository;
import com.company.supportTicket.repository.TicketRepositoryImpl;

public class TicketRepositoryImplTest {

	public static void main(String[] args) {

		TicketRepository repository = new TicketRepositoryImpl();

		// Find ticket
		Optional<Ticket> result = repository.findById(1001);

		// Print ticket if available
		result.ifPresent(System.out::println);

		// Check ticket existence
		System.out.println(repository.existsById(1001));

		// Get all tickets
		System.out.println(repository.findAll().size());
	}

}
