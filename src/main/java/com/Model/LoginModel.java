package com.Model;

public class LoginModel {
	
	private int Account_Number;
	private String FirstName;
	private String LastName;
	private String Mail;
	private Long Mobile;
	private int Pin;
	private int Balance;
	
	public LoginModel() {
		super();
	}
	
	public LoginModel(int account_Number, String firstName, String lastName, String mail, Long mobile, int pin,int Balance) {
		super();
		this.Account_Number = account_Number;
		this.FirstName = firstName;
		this.LastName = lastName;
		this.Mail = mail;
		this.Mobile = mobile;
		this.Pin = pin;
		this.Balance = Balance;
	}
	
	
	public int getAccount_Number() {
		return Account_Number;
	}
	public void setAccount_Number(int account_Number) {
		Account_Number = account_Number;
	}
	
	public String getFirstName() {
		return FirstName;
	}
	public void setFirstName(String firstName) {
		FirstName = firstName;
	}
	
	public String getLastName() {
		return LastName;
	}
	public void setLastName(String lastName) {
		LastName = lastName;
	}
	
	public String getMail() {
		return Mail;
	}
	public void setMail(String mail) {
		Mail = mail;
	}
	
	public Long getMobile() {
		return Mobile;
	}
	public void setMobile(Long mobile) {
		Mobile = mobile;
	}
	
	public int getPin() {
		return Pin;
	}
	public void setPin(int pin) {
		Pin = pin;
	}
	
	public int getBalance() {
		return Balance;
	}
	public void setBalance(int Balance) {
		this.Balance = Balance;
	}
	
	@Override
	public String toString() {
		return "LoginModel [Account_Number=" + Account_Number + ", FirstName=" + FirstName + ", LastName=" + LastName
				+ ", Mail=" + Mail + ", Mobile=" + Mobile +  ", Balance=" + Balance +"]";
	}

	
}
