package com.appliance.dao;
import com.appliance.bean.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.appliance.util.DBUtil;

public class CustomerDAO {
     
	public Customer findCustomer(String CustomerId) {
		Customer customer=null;
		try {
			Connection con=DBUtil.getInstance();
			PreparedStatement ps=con.prepareStatement("Select * from customer_tbl where customer_id=?");
			ps.setString(1, CustomerId);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				customer= new Customer(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8));
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return customer;
	}
	
public List<Customer> viewAllCustomers() {
	List<Customer> list=new ArrayList<>();
	try {
		Connection con=DBUtil.getInstance();
		PreparedStatement ps=con.prepareStatement("Select * from customer_tbl");
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			Customer customer= new Customer(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6),rs.getString(7),rs.getString(8));
            list.add(customer);
		}
	}
	catch (Exception e) {
		e.printStackTrace();
	}
	return list;	
	
}


public boolean insertCustomer(Customer customer) {
	try {
		Connection con=DBUtil.getInstance();
		PreparedStatement ps=con.prepareStatement("insert into customer_tbl values(?,?,?,?,?,?,?,?)");
		ps.setString(1, customer.getCustomerID());
		ps.setString(2, customer.getFullName());
		ps.setString(3, customer.getMobile());
		ps.setString(4, customer.getEmail());
		ps.setString(5, customer.getAddressLine1());
		ps.setString(6, customer.getAddressLine2());
		ps.setString(7, customer.getCity());
		ps.setString(8, customer.getStatus());
		int res=ps.executeUpdate();
		if(res>0)
			return true;
	}
	catch(Exception e) {
		e.printStackTrace();
		}
	return false;
}

public boolean updateCustomerStatus(String customerID,String status) {
	try {
		Connection con=DBUtil.getInstance();
		PreparedStatement ps=con.prepareStatement("update customer_tbl set status=? where Customer_id=?");
		ps.setString(1,status);
		ps.setString(2, customerID);
		int res=ps.executeUpdate();
		return res>0;
}
	catch(Exception e) {
		e.printStackTrace();
		}
	return false;
}

public boolean deleteCustomer(String customerID) { 
	try {
		Connection con=DBUtil.getInstance();
		PreparedStatement ps=con.prepareStatement("delete from customer_tbl where customer_id=?");
		ps.setString(1, customerID);
		int res=ps.executeUpdate();
		return res>0;
}
	catch(Exception e) {
		e.printStackTrace();
		}
	return false;
}


}

