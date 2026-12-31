package com.company.supportTicket.testing;

import java.util.Optional;

import com.company.supportTicket.model.SupportAgent;
import com.company.supportTicket.repository.SupportAgentRepository;
import com.company.supportTicket.repository.SupportAgentRepositoryImpl;

/**
 * Testing the agent ID 201 return the details of this agent.
 */
public class SupportAgentRepositoryImplTest {

	public static void main(String[] args) {
		SupportAgentRepository repository = new SupportAgentRepositoryImpl();

		Optional<SupportAgent> agent = repository.findById(201);

		agent.ifPresent(System.out::println);
	}

}
