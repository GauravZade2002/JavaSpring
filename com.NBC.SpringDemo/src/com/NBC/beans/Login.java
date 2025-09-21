package com.NBC.beans;

public class Login {
	private int TellerId;
	private String Password;
	public int getTellerId() {
		return TellerId;
	}
	public void setTellerId(int tellerId) {
		TellerId = tellerId;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		Password = password;
	}
	public void display() {
		System.out.println("teller id "+this.TellerId+"\nTeller Password "+this.Password);
	}
	
}
