package com.company.supportTicket.dto;

import com.company.supportTicket.enums.Priority;

public class TicketRequest {

	private int customerId;
	private String issueTitle;
	private String describtion;
	private Priority priority;

	/**
	 *  Default Constructor
	 */
	public TicketRequest() {

	}

	/**
	 * Parameterized constructor
	 * 
	 * @param customerId
	 * @param issueTitle
	 * @param describtion
	 * @param priority
	 */
	public TicketRequest(int customerId, String issueTitle, String describtion, Priority priority) {
		super();
		this.customerId = customerId;
		this.issueTitle = issueTitle;
		this.describtion = describtion;
		this.priority = priority;
	}

	/**
	 * Getter and Setter
	 * 
	 * @return
	 */
	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getIssueTitle() {
		return issueTitle;
	}

	public void setIssueTitle(String issueTitle) {
		this.issueTitle = issueTitle;
	}

	public String getDescribtion() {
		return describtion;
	}

	public void setDescribtion(String describtion) {
		this.describtion = describtion;
	}

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

}
