package com.huisa.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

	private static final String TOPIC = "produc_topic"; 
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate; 

	
	public void sendMessage(String message) {
		System.out.println("Enviando mensaje a topico producto:" + message); 
		kafkaTemplate.send(TOPIC,message); 
	}


}



