package com.ceyloncompass.adminside.repository;

import com.ceyloncompass.adminside.model.SupportTicket;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SupportTicketRepository extends MongoRepository<SupportTicket, String> {
}
