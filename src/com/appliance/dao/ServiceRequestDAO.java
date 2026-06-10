package com.appliance.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.appliance.bean.*;
import com.appliance.util.DBUtil;
import java.sql.Date;
public class ServiceRequestDAO {
	public static int generateRequestID() {

	    int requestId = 0;

	    try {
	        Connection con = DBUtil.getInstance();

	        PreparedStatement ps =
	            con.prepareStatement(
	                "SELECT service_req_seq.NEXTVAL FROM dual"
	            );

	        ResultSet rs = ps.executeQuery();

	        if(rs.next()) {
	            requestId = rs.getInt(1);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return requestId;
	}

 public boolean insertServiceRequest(ServiceRequest request) {
	 try {
			Connection con=DBUtil.getInstance();
			PreparedStatement ps=con.prepareStatement("insert into service_req_tbl values(?,?,?,?,?,?,?,?,?,?,?,?,?)");
			ps.setInt(1, request.getRequestId());
			ps.setString(2, request.getCustomerId());
			ps.setString(3, request.getApplianceType());
			ps.setString(4, request.getBrandModel());
			ps.setString(5, request.getProblemDescription());
			ps.setDate(6, request.getRequestDate());
			ps.setDate(7,request.getPreferredDate());
			ps.setString(8, request.getAssignedTechnician());
			ps.setDate(9, request.getVisitDate());
			ps.setString(10, request.getVisitSlot());
			ps.setBigDecimal(11, request.getServiceCharge());
			ps.setString(12, request.getResolutionRemarks());
			ps.setString(13, request.getStatus());
			int res = ps.executeUpdate();
			return res>0;
 }
	 catch(Exception e) {
		 e.printStackTrace();
	 }
	 return false;
}
 
 public ServiceRequest findServiceRequest(int requestId) {

	    ServiceRequest serv_req = null;

	    try {
	        Connection con = DBUtil.getInstance();

	        PreparedStatement ps = con.prepareStatement(
	            "SELECT * FROM service_req_tbl WHERE request_id=?"
	        );

	        ps.setInt(1, requestId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            serv_req = new ServiceRequest(
	                rs.getInt("request_id"),
	                rs.getString("customer_id"),
	                rs.getString("appliance_type"),
	                rs.getString("brand_model"),
	                rs.getString("problem_description"),
	                rs.getDate("request_date"),
	                rs.getDate("preferred_date"),
	                rs.getString("assigned_technician"),
	                rs.getDate("visit_date"),
	                rs.getString("visit_slot"),
	                rs.getBigDecimal("service_charge"),
	                rs.getString("resolution_remarks"),
	                rs.getString("status")
	            );
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return serv_req;
	}
 
 public boolean updateAssignment(int requestID,String technician,java.sql.Date visitDate,String visitSlot,String newStatus) {
	    try {

	        Connection con = DBUtil.getInstance();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE service_req_tbl " +
	            "SET assigned_technician=?, " +
	            "visit_date=?, " +
	            "visit_slot=?, " +
	            "status=? " +
	            "WHERE request_id=?"
	        );

	        ps.setString(1, technician);
	        ps.setDate(2, visitDate);
	        ps.setString(3, visitSlot);
	        ps.setString(4, newStatus);
	        ps.setInt(5, requestID);

	        int res = ps.executeUpdate();

	        return res > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
 public boolean closeRequest(
	        int requestID,
	        java.math.BigDecimal serviceCharge,
	        String resolutionRemarks,
	        String newStatus) {

	    try {

	        Connection con = DBUtil.getInstance();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE service_req_tbl " +
	            "SET service_charge=?, " +
	            "resolution_remarks=?, " +
	            "status=? " +
	            "WHERE request_id=?"
	        );

	        ps.setBigDecimal(1, serviceCharge);
	        ps.setString(2, resolutionRemarks);
	        ps.setString(3, newStatus);
	        ps.setInt(4, requestID);

	        int res = ps.executeUpdate();

	        return res > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
 public List<ServiceRequest> findRequestsByCustomer(
	        String customerID) {

	    List<ServiceRequest> list = new ArrayList<>();

	    try {

	        Connection con = DBUtil.getInstance();

	        PreparedStatement ps = con.prepareStatement(
	            "SELECT * FROM service_req_tbl " +
	            "WHERE customer_id=?"
	        );

	        ps.setString(1, customerID);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            ServiceRequest req =
	                new ServiceRequest(
	                    rs.getInt("request_id"),
	                    rs.getString("customer_id"),
	                    rs.getString("appliance_type"),
	                    rs.getString("brand_model"),
	                    rs.getString("problem_description"),
	                    rs.getDate("request_date"),
	                    rs.getDate("preferred_date"),
	                    rs.getString("assigned_technician"),
	                    rs.getDate("visit_date"),
	                    rs.getString("visit_slot"),
	                    rs.getBigDecimal("service_charge"),
	                    rs.getString("resolution_remarks"),
	                    rs.getString("status")
	                );

	            list.add(req);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
 
 public List<ServiceRequest>findRequestsByTechnicianAndSlot(
         String technician,
         java.sql.Date visitDate,
         String visitSlot) {

     List<ServiceRequest> list =
             new ArrayList<>();

     try {

         Connection con = DBUtil.getInstance();

         PreparedStatement ps =
             con.prepareStatement(
                 "SELECT * FROM service_req_tbl " +
                 "WHERE assigned_technician=? " +
                 "AND visit_date=? " +
                 "AND visit_slot=?"
             );

         ps.setString(1, technician);
         ps.setDate(2, visitDate);
         ps.setString(3, visitSlot);

         ResultSet rs = ps.executeQuery();

         while (rs.next()) {

             ServiceRequest req =
                 new ServiceRequest(
                     rs.getInt("request_id"),
                     rs.getString("customer_id"),
                     rs.getString("appliance_type"),
                     rs.getString("brand_model"),
                     rs.getString("problem_description"),
                     rs.getDate("request_date"),
                     rs.getDate("preferred_date"),
                     rs.getString("assigned_technician"),
                     rs.getDate("visit_date"),
                     rs.getString("visit_slot"),
                     rs.getBigDecimal("service_charge"),
                     rs.getString("resolution_remarks"),
                     rs.getString("status")
                 );

             list.add(req);
         }

     } catch (Exception e) {
         e.printStackTrace();
     }

     return list;
 }
 public List<ServiceRequest>findActiveRequestsForCustomer(String customerID) {

     List<ServiceRequest> list =
             new ArrayList<>();

     try {

         Connection con = DBUtil.getInstance();

         PreparedStatement ps =
             con.prepareStatement(
                 "SELECT * FROM service_req_tbl " +
                 "WHERE customer_id=? " +
                 "AND status IN ('LOGGED','ASSIGNED')"
             );

         ps.setString(1, customerID);

         ResultSet rs = ps.executeQuery();

         while (rs.next()) {

             ServiceRequest req =
                 new ServiceRequest(
                     rs.getInt("request_id"),
                     rs.getString("customer_id"),
                     rs.getString("appliance_type"),
                     rs.getString("brand_model"),
                     rs.getString("problem_description"),
                     rs.getDate("request_date"),
                     rs.getDate("preferred_date"),
                     rs.getString("assigned_technician"),
                     rs.getDate("visit_date"),
                     rs.getString("visit_slot"),
                     rs.getBigDecimal("service_charge"),
                     rs.getString("resolution_remarks"),
                     rs.getString("status")
                 );

             list.add(req);
         }

     } catch (Exception e) {
         e.printStackTrace();
     }

     return list;
 }
 
 }
 

