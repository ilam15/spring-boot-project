// package com.example.db_connection.service;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import com.example.db_connection.entity.Ticket;
// import com.example.db_connection.exception.ResourceNotFoundException;
// import com.example.db_connection.repository.TicketRepository;

// @Service
// public class TicketService {
//      @Autowired
//     private TicketRepository TicketRepository;

//     public Ticket createTicket(Ticket Ticket){
//         return TicketRepository.save(Ticket);
//     }
//      public Ticket getTicketById(Long id){
//         return TicketRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("id not found!"));
//     }
// }
