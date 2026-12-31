package com.company.supportTicket.constants;

public final class ApplicationConstants {

	/**
	 * 1. Prevent object creation
	 */

	private ApplicationConstants() {

	}

	/**
	 * 2. Application information
	 */

	public static final String APPLICATION_NAME = "Support Ticket Management System";

	/**
	 * 3. Success messages
	 */
	public static final String TICKET_CREATED = "Ticket updated successfully.";

	public static final String TICKET_ASSIGNED = "Ticket assigned successfully.";

	public static final String TICKET_CLOSED = "Ticket Closed Successfully.";

	/**
	 * 4. Error messages
	 */
	public static final String CUSTOMER_NOT_FOUND = "Customer not found.";

	public static final String AGENT_NOT_FOUND = "Support agent not found.";

	public static final String TICKET_NOT_FOUND = "Ticket not found.";

	/**
	 * 5. Default values
	 */
	public static final int UNASSIGNED_AGENT_ID = 0;

}
