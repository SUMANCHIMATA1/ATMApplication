package com.DAO;

import java.util.List;

import com.Model.HistoryModel;
import com.Model.LoginModel;
import com.Model.PinChangeModel;
import com.Model.RegisterModel;
import com.Model.TransactionModel;

public interface AtmInterface {
	public void insertUser(RegisterModel r1);

	public void selectUser(RegisterModel r1);

	public boolean checkLogin(LoginModel l1);

	public void depositMethod(TransactionModel t1);

	public void withdrawMethod(TransactionModel t1);

	public void ChangePin(PinChangeModel pc1);

	public List<HistoryModel> History(HistoryModel hm1);

}
