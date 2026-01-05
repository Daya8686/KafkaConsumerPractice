package com.practice.kafkaConsumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.practice.kafkaConsumer.DTO.MessageDto;

@Service
public class MessageSenderService {
	
//	@KafkaListener(topics = "firstTest", groupId = "my-group")
//	public void sendMessage(String message) {
//		System.out.println("Message is: "+message);
//	}
	
	@KafkaListener(topics = "my-topic", groupId = "my-group")
	public void sendMessageObj(MessageDto messageDto) {
		System.out.println(messageDto.toString());
	}

}
