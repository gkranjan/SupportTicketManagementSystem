package com.company.supportTicket.testing;

import com.company.supportTicket.database.TicketDatabase;

public class DatabaseTest {

	public static void main(String[] args) {

		System.out.println("Total Customers: " + TicketDatabase.customerDB.size());

		System.out.println("Total Agents: " + TicketDatabase.agentDB.size());

		System.out.println("Total tickets: " + TicketDatabase.ticketDB.size());

		System.out.println("\nAll Ticket: ");

		TicketDatabase.ticketDB.forEach((id, ticket) -> {
			System.out.println(ticket);
		});
	}

}
