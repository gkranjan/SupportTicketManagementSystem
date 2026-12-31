package com.company.supportTicket.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class TicketIdGenerator {

	/**
	 * 1. Maintain the next ticket ID
	 */
	private static final AtomicInteger COUNTER = new AtomicInteger(1003);

	/**
	 * 2. Prevent object creation
	 */
	private TicketIdGenerator() {

	}

	/**
	 * 3. Generate a unique ticket ID
	 */
	public static int generateTicketId() {
		return COUNTER.incrementAndGet();
	}

}
