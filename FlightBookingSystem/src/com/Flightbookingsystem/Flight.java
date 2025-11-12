package com.Flightbookingsystem;

public class Flight {
	private String flightNo;
	private String source;
	private String destination;
	private double prize;
	
	public Flight(String flightNo,String source,String destination,double prize) {
		this.flightNo=flightNo;
		this.source=source;
		this.destination=destination;
		this.prize=prize;
	}
	public String getFlightNo() {
		return flightNo;
	}
	public String getSource() {
		return source;
	}
	public String getDestination() {
		return destination;
	}
	public double getPrice() {
		return prize;
	}
}
