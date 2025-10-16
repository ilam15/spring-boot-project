// package com.example.db_connection.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.db_connection.entity.Ticket;
// import com.example.db_connection.service.TicketService;

// @RestController
// @RequestMapping("/api/tickets")
// public class TicketController {
//     @Autowired
//     private TicketService TicketService;

//     @PostMapping
//     public ResponseEntity<Ticket>createTicket(@RequestBody Ticket Ticket){
//         return ResponseEntity.ok(TicketService.createTicket(Ticket));
//     }
//     public ResponseEntity<Ticket>getTicketById(@PathVariable Long id){
//         return ResponseEntity.ok(TicketService.getTicketById(id));
//     }
    
// }
