package com.company.supportTicket.database;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.company.supportTicket.enums.Priority;
import com.company.supportTicket.enums.TicketStatus;
import com.company.supportTicket.model.Customer;
import com.company.supportTicket.model.SupportAgent;
import com.company.supportTicket.model.Ticket;

/**
 * Provides temporary in-memory storage for application data.
 */
public class TicketDatabase {

	/**
	 * 1. Object Stores all ticket records
	 */
	public static final Map<Integer, Ticket> ticketDB = new HashMap<>();

	/**
	 * 2. Object Stores all customer records
	 */
	public static final Map<Integer, Customer> customerDB = new HashMap<>();

	/**
	 * 3. Object Stores all support agent records
	 */
	public static final Map<Integer, SupportAgent> agentDB = new HashMap<>();

	/**
	 * Data: Initialized sample data when the class is loaded
	 */

	static {
		/**
		 * 2.Object-> Adding Sample customers
		 */

		customerDB.put(101, new Customer(101, "Rahul", "rahul@gmail.com", "974512345", true));

		customerDB.put(102, new Customer(102, "Amit", "amit@gmail.com", "7896324578", true));

		customerDB.put(103, new Customer(103, "Priya", "priya@gmail.com", "9876543212", true));

		/**
		 * 3. Object -> Adding sample support agents
		 */

		agentDB.put(201, new SupportAgent(201, "John", "John@company.com", "Technical", true));

		agentDB.put(202, new SupportAgent(202, "Neha", "neha@company.com", "Billing", true));

		agentDB.put(203, new SupportAgent(203, "Rohit", "rohit@company.com", "Network", false));

		/**
		 * 1. Object-> Adding sample ticket
		 */

		ticketDB.put(1001, new Ticket(1001, 101, "Payment Failed", "Customer payment was not completed.", Priority.HIGH,
				TicketStatus.OPEN, 201, LocalDateTime.now()));

		ticketDB.put(1002, new Ticket(1002, 102, "Login Problem", "Customer is unable to login.", Priority.MEDIUM,
				TicketStatus.IN_PROGRESS, 202, LocalDateTime.now()));

		ticketDB.put(1003, new Ticket(1003, 103, "Internet Not Working", "Customer internet connection is down.",
				Priority.CRITICAL, TicketStatus.OPEN, 0, LocalDateTime.now()));

	}

}
