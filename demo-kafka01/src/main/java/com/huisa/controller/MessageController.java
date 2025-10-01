package com.huisa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.huisa.config.KafkaProducer;
import com.huisa.entity.Producto;

@RestController
@RequestMapping("/api/v1/message")
public class MessageController {

	
	@Autowired
	private KafkaProducer kafkaProducer; 
	
	@PostMapping()
	public String sendMessage(@RequestBody Producto producto) throws JsonProcessingException {
		
		ObjectMapper objectMapper = new ObjectMapper(); 
		String message =  objectMapper.writeValueAsString(producto);
		kafkaProducer.sendMessage(message);
		return "Producto enviado a kafka:" + message; 
	}
}
