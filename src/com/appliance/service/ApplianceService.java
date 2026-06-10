package com.appliance.service;
import com.appliance.util.*;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.appliance.bean.Customer;
import com.appliance.bean.ServiceRequest;
import com.appliance.dao.CustomerDAO;
import com.appliance.dao.ServiceRequestDAO;

public class ApplianceService {
	
	public Customer viewCustomerDetails(String customerID) {
		if(customerID==null || customerID.trim().isEmpty()) {
			return null;
		}
		CustomerDAO dao=new CustomerDAO();
		Customer customer=dao.findCustomer(customerID);
		if(customer==null)
			return null;
		return customer;
	}

	
public List<Customer> viewAllCustomers(){
	CustomerDAO dao=new CustomerDAO();
	return dao.viewAllCustomers();
}

public boolean registerNewCustomer(Customer customer) throws ValidationException{
	CustomerDAO dao=new CustomerDAO();
	if(customer.getCustomerID()==null || customer.getCustomerID().isBlank() ||
			   customer.getFullName()==null || customer.getFullName().isBlank() ||
			   customer.getMobile()==null || customer.getMobile().isBlank() ||
			   customer.getAddressLine1()==null || customer.getAddressLine1().isBlank())
			{
			    throw new ValidationException();
			}
	
if (!customer.getMobile().matches("\\d{10,15}")) 
	throw new ValidationException();

if (dao.findCustomer(customer.getCustomerID()) != null) {
    throw new ValidationException();
}
   
if (customer.getStatus() == null ||
    customer.getStatus().trim().isEmpty()) {
    customer.setStatus("ACTIVE");
}

return dao.insertCustomer(customer);
}

public boolean logServiceRequest(String customerID,String applianceType,String brandModel,String problemDescription,java.sql.Date requestDate,java.sql.Date preferredVisitDate) throws ValidationException, ClassNotFoundException
{
	if(customerID == null || customerID.isBlank() || applianceType == null || applianceType.isBlank()|| problemDescription == null || problemDescription.isBlank()|| requestDate == null) {
        throw new ValidationException();
    }
	if(preferredVisitDate != null &&
			   preferredVisitDate.before(requestDate))
			{
			    throw new ValidationException();
			}
	CustomerDAO dao=new CustomerDAO();
	Customer customer=dao.findCustomer(customerID);
	if(customer==null || !customer.getStatus().equals("ACTIVE"))
		return false;
	
   int requestID = ServiceRequestDAO.generateRequestID();
    Connection con=DBUtil.getInstance();
    try {
    con.setAutoCommit(false);
    ServiceRequest req = new ServiceRequest();
    req.setRequestId(requestID);
    req.setCustomerId(customerID);
    req.setApplianceType(applianceType);
    req.setBrandModel(brandModel);
    req.setProblemDescription(problemDescription);
    req.setRequestDate(requestDate);
    req.setPreferredDate(preferredVisitDate);
    req.setStatus("LOGGED");
    req.setAssignedTechnician(null);
    req.setVisitDate(null);
    req.setVisitSlot(null);
    req.setServiceCharge(BigDecimal.ZERO);
    req.setResolutionRemarks(null);
     ServiceRequestDAO sd=new ServiceRequestDAO();
     boolean res=sd.insertServiceRequest(req);
     if(res) {
    	 con.commit();
    	 return true;
    	 }
     else {
     con.rollback();
     }
     }
    
    catch(Exception e) {
    	try {
    		con.rollback();
    	}
    	catch(Exception e2) {
    		e2.printStackTrace();
    	}
    }
   
    finally {
    	try {
    		 if(con != null)	
    	con.setAutoCommit(true);
    	}
    	catch(Exception e3) {
    		e3.printStackTrace();
    	}
    }
    return false;
}

public boolean assignTechnician(int requestId,String technicianName,java.sql.Date visitDate,String visitSlot) throws ValidationException,TechnicianOverbookedException, SQLException{
	if(requestId<=0 ||
			   technicianName==null || technicianName.isBlank() ||
			   visitDate==null ||
			   visitSlot==null || visitSlot.isBlank())
			{
			    throw new ValidationException();
			}
	ServiceRequestDAO sr=new ServiceRequestDAO();
	ServiceRequest res=sr.findServiceRequest(requestId);
	if(res==null) {
		return false;
		}
	if(!(res.getStatus().equalsIgnoreCase("logged") || res.getStatus().equalsIgnoreCase("ASSIGNED")))
	{	
		return false;
	}
	List<ServiceRequest> li=sr.findRequestsByTechnicianAndSlot(technicianName, visitDate, visitSlot);
	if(!li.isEmpty()) {
		throw new TechnicianOverbookedException();	
		}
	Connection con=null;
	 try {
		  con=DBUtil.getInstance();
		 con.setAutoCommit(false);
	 
	boolean finalres=sr.updateAssignment(requestId, technicianName, visitDate, visitSlot,"ASSIGNED");
	
	if(finalres) {
			 con.commit();
			 return true;
		 }
	else {
		try {
		con.rollback();
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
	}	
	}
	 
	 catch(Exception e) {

		    if(con != null) {
		        try {
		            con.rollback();
		        } catch(Exception ex) {
		            ex.printStackTrace();
		        }
		    }

		    e.printStackTrace();
		}
	return false;
}

public boolean closeServiceRequest(int requestID,java.math.BigDecimal serviceCharge,String resolutionRemarks,boolean cancelled) throws ValidationException, SQLException{
	String newStatus = cancelled ? "CANCELLED" : "COMPLETED";
	if(requestID<=0 ||
			   serviceCharge==null ||
			   serviceCharge.compareTo(BigDecimal.ZERO)<0)
			{
			    throw new ValidationException();
			}
	ServiceRequestDAO sr=new ServiceRequestDAO();
	ServiceRequest ser= sr.findServiceRequest(requestID);
	if(ser==null || ser.getStatus().equalsIgnoreCase("completed") || ser.getStatus().equalsIgnoreCase("cancelled")){
		return false;
	}
	
	Connection con=null;
	try {
		con=DBUtil.getInstance();
		con.setAutoCommit(false);
	boolean res=sr.closeRequest(requestID, serviceCharge, resolutionRemarks, newStatus);
	if(res) {
		con.commit();
		return true;
	}
	con.rollback();
	}
	catch(Exception e) {
		if(con!=null) {
		try {
			con.rollback();
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		}
		e.printStackTrace();
	}
	finally {
		if(con!=null) {
		con.setAutoCommit(true);
		}
	}
	return false;
}

public List<ServiceRequest> listRequestByCustomer(String customerID){
	
	if(customerID==null || customerID.isBlank())
	{
	    return new ArrayList<>();
	}
	ServiceRequestDAO sr=new ServiceRequestDAO();
	return sr.findRequestsByCustomer(customerID);
}

public boolean removeCustomer(String customerID) throws ValidationException, ActiveRequestsExistException
{
	if(customerID == null || customerID.isBlank() ) {
		throw new ValidationException();
		}
	ServiceRequestDAO sr=new ServiceRequestDAO();
	List<ServiceRequest> li=sr.findActiveRequestsForCustomer(customerID);
   if(!li.isEmpty()) {
	   throw new ActiveRequestsExistException();
	   }
	   CustomerDAO c= new CustomerDAO();
	 
	return c.deleteCustomer(customerID);
}
}
