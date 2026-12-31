package com.company.supportTicket.main;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import com.company.supportTicket.controller.TicketController;
import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.model.Ticket;
import com.company.supportTicket.repository.CustomerRepository;
import com.company.supportTicket.repository.CustomerRepositoryImpl;
import com.company.supportTicket.repository.SupportAgentRepository;
import com.company.supportTicket.repository.SupportAgentRepositoryImpl;
import com.company.supportTicket.repository.TicketRepository;
import com.company.supportTicket.repository.TicketRepositoryImpl;
import com.company.supportTicket.service.TicketService;
import com.company.supportTicket.service.TicketServiceImpl;
import com.company.supportTicket.validation.TicketValidator;

public class SupportTicketApplication {

	public static void main(String[] args) {

		/**
		 * 1. Create repository objects
		 */
		TicketRepository ticketRepository = new TicketRepositoryImpl();

		CustomerRepository customerRepository = new CustomerRepositoryImpl();

		SupportAgentRepository agentRepository = new SupportAgentRepositoryImpl();

		/**
		 * 2. Create validator object
		 */
		TicketValidator ticketValidator = new TicketValidator();

		/**
		 * 3. Create service object using constructor injection
		 */
		TicketService ticketService = new TicketServiceImpl(ticketRepository, customerRepository, agentRepository,
				ticketValidator);

		/**
		 * 4. Create controller object
		 */
		TicketController controller = new TicketController(ticketService);

		/**
		 * 5. Start console application
		 */
		startApplication(controller);
	}

	/**
	 * 6. Create method Start Application
	 */

	private static void startApplication(TicketController controller) {
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n==================================");
			System.out.println(" SUPPORT TICKET MANAGEMENT SYSTEM");
			System.out.println("==================================");

			System.out.println("1. Create Ticket");
			System.out.println("2. View All Tickets");
			System.out.println("3. Find Ticket By ID");
			System.out.println("4. Search Tickets");
			System.out.println("5. Exit");

			System.out.print("Enter your choice: ");

			try {
				int choice = Integer.parseInt(scanner.nextLine());

				switch (choice) {

				case 1:

					createTicket(scanner, controller);
					break;

				case 2:
					viewAllTickets(controller);
					break;

				case 3:
					findTicket(scanner, controller);
					break;

				case 4:
					searchTickets(scanner, controller);
					break;

				case 5:
					System.out.println("Appication closed.");
					scanner.close();
					return;

				default:
					System.out.println("Invalid menu choice.");

				}

			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number.");
			} catch (RuntimeException e) {
				System.out.println("Error: " + e.getMessage());
			}

		}
	}

	/**
	 * 7. Create a new support ticket
	 */
	private static void createTicket(Scanner scanner, TicketController controller) {
		Ticket ticket = new Ticket();

		System.out.println("Enter customer ID: ");

		ticket.setCustomerId(Integer.parseInt(scanner.nextLine()));

		System.out.println("Enter Issue Title: ");
		ticket.setIssueTitle(scanner.nextLine());

		System.out.println("Enter Describtion: ");
		ticket.setDescribtion(scanner.nextLine());

		System.out.println("Enter Priority (LOW, MEDIUM, HIGH, CRITICAL): ");
		ticket.setPriority(Priority.valueOf(scanner.nextLine().trim().toUpperCase()));

		ticket.setCreatedAt(LocalDateTime.now());

		ticket.setAssignedAgentId(0);

		Ticket createdTicket = controller.createTicket(ticket);

		System.out.println("\nTicket created successfully!");
		System.out.println(createdTicket);
	}

	/**
	 * 8. Display all support tickets
	 */
	private static void viewAllTickets(TicketController controller) {

		List<Ticket> tickets = controller.getAllTickets();

		if (tickets.isEmpty()) {
			System.out.println("No tickets available.");
			return;
		}

		System.out.println("\n==================== ALL SUPPORT TICKETS ====================");

		System.out.printf("%-8s %-10s %-25s %-12s %-15s %-10s%n", "ID", "CUSTOMER", "ISSUE TITLE", "PRIORITY", "STATUS",
				"AGENT");

		System.out.println("--------------------------------------------------------------------------");

		for (Ticket ticket : tickets) {

			System.out.printf("%-8d %-10d %-25s %-12s %-15s %-10d%n", ticket.getTicketId(), ticket.getCustomerId(),
					ticket.getIssueTitle(), ticket.getPriority(), ticket.getStatus(), ticket.getAssignedAgentId());
		}

		System.out.println("--------------------------------------------------------------------------");
		System.out.println("Total Tickets: " + tickets.size());
	}

	/**
	 * 9. Find ticket using ticket ID
	 */
	private static void findTicket(Scanner scanner, TicketController controller) {

		int ticketId = Integer.parseInt(scanner.nextLine());

		Ticket ticket = controller.getTicketById(ticketId);
		System.out.println(ticket);
	}

	/**
	 * 10. Search tickets using issue title
	 */
	private static void searchTickets(Scanner scanner, TicketController controller) {

		System.out.println("Enter search keyword: ");
		String keyword = scanner.nextLine();

		List<Ticket> tickets = controller.searchTickets(keyword);

		if (tickets.isEmpty()) {
			System.out.println("No matching tickets found.");

			return;
		}
		tickets.forEach(System.out::println);

	}

}
