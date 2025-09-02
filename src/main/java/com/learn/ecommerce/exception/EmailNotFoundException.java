package com.learn.ecommerce.exception;

@SuppressWarnings("serial")
public class EmailNotFoundException extends RuntimeException {
	
	public EmailNotFoundException() {
	}

	public EmailNotFoundException(String message) {
		super(message);
	}
}
