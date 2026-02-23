package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import reactor.core.publisher.Mono;

@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService service;
	
	@GetMapping("/book")
	public String bookTicket(Model model){
		
		model.addAttribute("passenger",new Passenger());
		model.addAttribute("ticket",new Ticket());
		return "bookTicket";
	}
	
	@PostMapping("/bookTicket")
	public String bookTicket(@ModelAttribute Passenger p, Model model){
		
		Mono<Ticket> mono = service.bookTicket(p);
		//model.addAttribute("msg", "Ticket Booked! Your ticket number is "+ mono.block().getTicketNum());
		model.addAttribute("msg", "Your ticket is booked!");
		model.addAttribute("ticket", mono);
		model.addAttribute("passenger",new Passenger());
		return "bookTicket";
	}
	
	@GetMapping("/tickets")
	public String getTickets(Model model){
		Mono<Ticket[]> list = service.getTickets();
		
		model.addAttribute("tickets",list);
		
		
		return "index";
	}
}
