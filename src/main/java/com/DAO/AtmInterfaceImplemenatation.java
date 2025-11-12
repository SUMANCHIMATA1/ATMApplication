package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Model.HistoryModel;
import com.Model.LoginModel;
import com.Model.PinChangeModel;
import com.Model.RegisterModel;
import com.Model.TransactionModel;

public class AtmInterfaceImplemenatation implements AtmInterface{
	static Connection con = ClassConnectionEstablish.ConnectionEstablish();

	public void insertUser(RegisterModel r1) {
		try {
			PreparedStatement ps = con.prepareStatement(
					"insert into registration(Firstname,LastName,Mail,Mobile,Pin) " + "values(?,?,?,?,?)");
			ps.setString(1, r1.getFirstName());
			ps.setString(2, r1.getLastName());
			ps.setString(3, r1.getMail());
			ps.setLong(4, r1.getMobile());
			ps.setLong(5, r1.getPin());

			int n = ps.executeUpdate();

			if (n > 0) {

				selectUser(r1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void selectUser(RegisterModel r1) {
		try {
			PreparedStatement ps = con
					.prepareStatement("select Account_Number from registration where FirstName=? and Mobile=?");
			ps.setString(1, r1.getFirstName());
			ps.setLong(2, r1.getMobile());
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				r1.setAccount_Number(rs.getInt(1));
				break;
			}
			System.out.println(r1.getAccount_Number());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public boolean checkLogin(LoginModel l1) {
		boolean status = false;
		try {
			PreparedStatement ps = con.prepareStatement("select * from registration where Account_Number=? and Pin =?");
			ps.setInt(1, l1.getAccount_Number());
			ps.setInt(2, l1.getPin());
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				status = true;
				l1.setAccount_Number(rs.getInt(1));
				l1.setFirstName(rs.getString(2));
				l1.setLastName(rs.getString(3));
				l1.setMail(rs.getString(4));
				l1.setMobile(rs.getLong(5));
				l1.setBalance(rs.getInt(7));
			}

		} catch (Exception e) {
			System.out.println();
		}
		return status;
	}

	public void depositMethod(TransactionModel t1) {
		try {
			PreparedStatement ps = con
					.prepareStatement("UPDATE registration SET Balance = Balance + ? " + "WHERE account_number = ?");
			ps.setInt(1, t1.getAmount());
			ps.setInt(2, t1.getAccount_Number());
			int n = ps.executeUpdate();
			if (n > 0) {
				ps = con.prepareStatement("select Balance from registration where Account_Number=? ");
				ps.setInt(1, t1.getAccount_Number());
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					t1.setBalance(rs.getInt(1));
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void withdrawMethod(TransactionModel t1) {
		try {
			PreparedStatement ps = con
					.prepareStatement("update registration set Balance = Balance- ?" + " where account_number=?");
			ps.setInt(1, t1.getAmount());
			ps.setInt(2, t1.getAccount_Number());
			int n = ps.executeUpdate();
			if (n > 0) {
				ps = con.prepareStatement("select Balance from registration where Account_Number=? ");
				ps.setInt(1, t1.getAccount_Number());
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					t1.setBalance(rs.getInt(1));
				}

			}
		} catch (Exception e) {
			System.out.println();
		}

	}

	public void ChangePin(PinChangeModel pc1) {
		try {
			PreparedStatement ps = con
					.prepareStatement("select Account_Number from registration where Account_Number=? and Pin = ?");
			ps.setInt(1, pc1.getAccount_Number());
			ps.setInt(2, pc1.getOldPin());
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				ps = con.prepareStatement("Update registration set Pin = ? where Account_Number=?");
				ps.setInt(1, pc1.getNewPin());
				ps.setInt(2, pc1.getAccount_Number());
				int n = ps.executeUpdate();
				if (n > 0) {
					System.out.println("Pin Updated");
				}
			} else {
				System.out.println("Incorrect Pin");
			}
		} catch (Exception e) {

		}

	}

	public List<HistoryModel> History(HistoryModel hm1) {
		List<HistoryModel> lhm1 = new ArrayList<>();
		try {
			PreparedStatement ps = con
					.prepareStatement("select * from transaction where Account_Number=? order by Date_time");
			ps.setInt(1, hm1.getAccount_Number());
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				HistoryModel mobj = new HistoryModel();
				mobj.setAccount_Number(rs.getInt(1));
				mobj.setAmount(rs.getInt(2));
				mobj.setType(rs.getString(3));
				mobj.setDate(rs.getString(4));
				mobj.setBalance(rs.getInt(5));

				lhm1.add(mobj);
			}

		} catch (Exception e) {
			System.out.println("Exception");

		}

		return lhm1;

	}

}
