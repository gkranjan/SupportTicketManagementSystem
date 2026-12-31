package com.company.supportTicket.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.company.supportTicket.database.TicketDatabase;
import com.company.supportTicket.model.SupportAgent;

public class SupportAgentRepositoryImpl implements SupportAgentRepository {

	/**
	 * 1.
	 */
	@Override
	public void save(SupportAgent agent) {
		TicketDatabase.agentDB.put(agent.getAgentId(), agent);
	}

	/**
	 * 2.
	 */
	@Override
	public Optional<SupportAgent> findById(int agentId) {

		return Optional.ofNullable(TicketDatabase.agentDB.get(agentId));
	}

	/**
	 * 3.
	 */
	@Override
	public List<SupportAgent> findAll() {

		return new ArrayList<>(TicketDatabase.agentDB.values());
	}

	/**
	 * 4.
	 */
	@Override
	public void update(SupportAgent agent) {

		TicketDatabase.agentDB.put(agent.getAgentId(), agent);
	}

	/**
	 * 5.
	 */
	@Override
	public void deleteById(int agentId) {

		TicketDatabase.agentDB.remove(agentId);
	}

	/**
	 * 6.
	 */
	@Override
	public boolean existsById(int agentId) {

		return TicketDatabase.agentDB.containsKey(agentId);
	}

}
