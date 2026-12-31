package com.company.supportTicket.repository;

import java.util.List;
import java.util.Optional;

import com.company.supportTicket.model.SupportAgent;

public interface SupportAgentRepository {

	/**
	 * 1. Save a new support agent
	 */

	void save(SupportAgent agent);

	/**
	 * 2. Find support agent using agent ID
	 */
	Optional<SupportAgent> findById(int agentId);

	/**
	 * 3. Get all support agents
	 */
	List<SupportAgent> findAll();

	/**
	 * 4. Update existing support agent
	 */
	void update(SupportAgent agent);

	/**
	 * 5. Delete support agent using ID
	 */
	void deleteById(int agentId);

	/**
	 * 6. Check whether support agent exists
	 */
	boolean existsById(int agentId);

}
