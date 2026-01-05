package com.practice.kafkaConsumer.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageDto {
	
	private String message;
	private LocalDateTime timeStamp;
	private String status;

}
