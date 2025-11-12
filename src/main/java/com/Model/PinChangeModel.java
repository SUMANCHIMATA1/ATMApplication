package com.Model;

public class PinChangeModel {
	private int Account_Number;
	private int oldPin;
	private int newPin;
	public PinChangeModel(int account_Number, int oldPin, int newPin) {
		super();
		Account_Number = account_Number;
		this.oldPin = oldPin;
		this.newPin = newPin;
	}
	
	@Override
	public String toString() {
		return "PinChangeModel [oldPin=" + oldPin + ", newPin=" + newPin + "]";
	}
	
	public int getAccount_Number() {
		return Account_Number;
	}

	public void setAccount_Number(int account_Number) {
		Account_Number = account_Number;
	}

	public PinChangeModel() {
		super();
	}
	public int getOldPin() {
		return oldPin;
	}
	public void setOldPin(int oldPin) {
		this.oldPin = oldPin;
	}
	public int getNewPin() {
		return newPin;
	}
	public void setNewPin(int newPin) {
		this.newPin = newPin;
	}
	
}
