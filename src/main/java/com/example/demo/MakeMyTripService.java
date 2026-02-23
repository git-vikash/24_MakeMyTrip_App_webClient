package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

@Service
public class MakeMyTripService {

	public Mono<Ticket> bookTicket(Passenger p) {
		String apiUrl="http://16.171.193.249:8080/book";
		
		WebClient client = WebClient.create();
		
		Mono<Ticket> mono = client
							.post()
							.uri(apiUrl)
							.body(BodyInserters.fromValue(p))
							.retrieve()
							.bodyToMono(Ticket.class);
		
		
		return mono;
	}
	
	public Mono<Ticket[]> getTickets(){
		String apiUrl="http://16.171.193.249:8080/tickets";
		
		WebClient client = WebClient.create();
		
		Mono<Ticket[]> mono=client
							.get()
							.uri(apiUrl)
							.retrieve()
							.bodyToMono(Ticket[].class);
		
		return mono;
	}
}
