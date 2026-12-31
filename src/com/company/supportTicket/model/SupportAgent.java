package com.company.supportTicket.model;

/**
 * Represents a support agent who handles customer tickets.
 */
public class SupportAgent {

	private int agentId; // Unique agent ID
	private String agentName; // Employee name
	private String email; // Official email
	private String department; // Technical, Billing, Network etc.
	private boolean available; // Agent currently available or not.

	/**
	 * Default constructor
	 */

	public SupportAgent() {

	}

	/**
	 * Parameterized constructor
	 * 
	 * @param agentId
	 * @param agentName
	 * @param email
	 * @param department
	 * @param available
	 */
	public SupportAgent(int agentId, String agentName, String email, String department, boolean available) {
		super();
		this.agentId = agentId;
		this.agentName = agentName;
		this.email = email;
		this.department = department;
		this.available = available;
	}

	/**
	 * Getter / Setter
	 * 
	 * @return
	 */
	public int getAgentId() {
		return agentId;
	}

	public void setAgentId(int agentId) {
		this.agentId = agentId;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	/**
	 * Display
	 */
	@Override
	public String toString() {
		return "SupportAgent [agentId=" + agentId + ", agentName=" + agentName + ", email=" + email + ", department="
				+ department + ", available=" + available + "]";
	}

}
