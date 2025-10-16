package com.example.trainbookingsystem.Controller;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.trainbookingsystem.entity.Ticket;
import com.example.trainbookingsystem.entity.Train;
import com.example.trainbookingsystem.entity.User;
import com.example.trainbookingsystem.repository.TicketRepository;
import com.example.trainbookingsystem.repository.TrainRepository;
import com.example.trainbookingsystem.repository.UserRepository;
import com.example.trainbookingsystem.service.TicketService;
import com.example.trainbookingsystem.service.TrainService;
import com.example.trainbookingsystem.service.UserService;

@ExtendWith(MockitoExtension.class)
public class TicketServiceTest {

    @Mock
    private TicketRepository TicketRepository;

    @InjectMocks
    private TicketService TicketService;

    private Ticket Ticket;
    
     @Mock
    private TrainRepository trainRepository;

    @InjectMocks
    private TrainService trainService;

    private Train train;

     @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        Ticket = new Ticket();
        Ticket.setId(2L);
        Ticket.setTrain(train);
        Ticket.setUser(user);
        train = new Train();
        train.setId(3L);
        train.setName("madras express");
        user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");
    }

    @Test
    void getAllTickets_ShouldReturnListOfTickets() {
        List<Ticket> Tickets = Arrays.asList(Ticket);
        when(TicketRepository.findAll()).thenReturn(Tickets);

        List<Ticket> result = TicketService.getAllTickets();

        assertEquals(1, result.size());
        assertEquals(Ticket.getTrain(), result.get(0).getTrain());
        assertEquals(Ticket.getUser(), result.get(0).getUser());
        verify(TicketRepository, times(1)).findAll();
    }

    @Test
    void getTicketById_WhenTicketExists_ShouldReturnTicket() {
        when(TicketRepository.findById(1L)).thenReturn(Optional.of(Ticket));

        Optional<Ticket> result = TicketService.getTicketById(1L);

        assertTrue(result.isPresent());
        assertEquals(Ticket.getTrain(), result.get().getTrain());
        assertEquals(Ticket.getUser(), result.get().getUser());
        verify(TicketRepository, times(1)).findById(1L);
    }

    @Test
    void getTicketById_WhenTicketDoesNotExist_ShouldReturnEmpty() {
        when(TicketRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<Ticket> result = TicketService.getTicketById(1L);

        assertFalse(result.isPresent());
        verify(TicketRepository, times(1)).findById(1L);
    }

    @Test
    void createTicket_ShouldSaveAndReturnTicket() {
       
        when(userService.getUserById(user.getId())).thenReturn(Optional.of(user));
        when(trainService.getTrainById(train.getId())).thenReturn(Optional.of(train));
        when(TicketRepository.save(any(Ticket.class))).thenReturn(Ticket);

        Ticket result = TicketService.createTicket(1L,3L);
        assertNotNull(result);
        assertEquals(train, result.getTrain());
        assertEquals(user, result.getUser());
        verify(TicketRepository, times(1)).save(any(Ticket.class));
    }

    @Test
    void updateTicket_WhenTicketExists_ShouldUpdateAndReturnTicket() {
        Ticket updatedTicket = new Ticket();
        updatedTicket.setTrain(train);
        updatedTicket.setUser(user);;

        when(TicketRepository.findById(1L)).thenReturn(Optional.of(Ticket));
        when(TicketRepository.save(any(Ticket.class))).thenReturn(Ticket);

        Ticket result = TicketService.updateTicket(1L, updatedTicket);

        assertEquals(updatedTicket.getTrain(), result.getTrain());
        assertEquals(updatedTicket.getUser(), result.getUser());
        verify(TicketRepository, times(1)).findById(1L);
        verify(TicketRepository, times(1)).save(Ticket);
    }

    @Test
    void updateTicket_WhenTicketDoesNotExist_ShouldThrowException() {
        when(TicketRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> TicketService.updateTicket(1L, Ticket));
        verify(TicketRepository, times(1)).findById(1L);
        verify(TicketRepository, never()).save(any(Ticket.class));
    }

    @Test
    void deleteTicket_ShouldDeleteTicket() {
        doNothing().when(TicketRepository).deleteById(1L);

        TicketService.deleteTicket(1L);

        verify(TicketRepository, times(1)).deleteById(1L);
    }
}
