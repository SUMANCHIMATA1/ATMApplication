package com.Model;

public class HistoryModel {
	String Date;
	int Account_Number;
	int amount;
	String type;
	int Balance;
	
	
	
	@Override
	public String toString() {
		return "HistoryModel [Date=" + Date + ", Account_Number=" + Account_Number + ", amount=" + amount + ", type="
				+ type + ", Balance=" + Balance + "]";
	}

	public HistoryModel() {
		super();
	}

	public HistoryModel(String date, int account_Number, int amount, String type, int balance) {
		super();
		Date = date;
		Account_Number = account_Number;
		this.amount = amount;
		this.type = type;
		Balance = balance;
	}
	
	public String getDate() {
		return Date;
	}
	public void setDate(String date) {
		Date = date;
	}
	
	public int getAccount_Number() {
		return Account_Number;
	}
	public void setAccount_Number(int account_Number) {
		Account_Number = account_Number;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getBalance() {
		return Balance;
	}
	public void setBalance(int balance) {
		Balance = balance;
	}

}
