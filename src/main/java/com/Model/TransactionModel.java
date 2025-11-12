package com.Model;

public class TransactionModel {
	private int Amount;
	private int Account_Number;
	private int Pin;
	private int Balance;

	public int getBalance() {
		return Balance;
	}

	public void setBalance(int balance) {
		Balance = balance;
	}

	public int getAccount_Number() {
		return Account_Number;
	}

	public void setAccount_Number(int account_Number) {
		Account_Number = account_Number;
	}

	public int getAmount() {
		return Amount;
	}

	public void setAmount(int amount) {
		this.Amount = amount;
	}
	public int getPin() {
		return Pin;
	}

	public void setPin(int Pin) {
		this.Pin = Pin;
	}
	

	public TransactionModel(int amount) {
		super();
		this.Amount = amount;
	}

	public TransactionModel() {
		super();
	}

	@Override
	public String toString() {
		return "TransactionModel [amount=" + Amount + "]";
	}
	
	
}
