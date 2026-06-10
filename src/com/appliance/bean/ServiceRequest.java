package com.appliance.bean;
import java.math.BigDecimal;
import java.sql.Date;
public class ServiceRequest {
        private int requestId;
        private String customerId;
        private String applianceType;
        private String brandModel;
        private String problemDescription;
        private Date requestDate; 
        private Date preferredDate;
        private String assignedTechnician;
        private Date visitDate;
        private String visitSlot;
        private java.math.BigDecimal serviceCharge;
        private String resolutionRemarks;
        private String status ;
        
        public ServiceRequest() {}
        
		public ServiceRequest(int requestId, String customerId, String applianceType, String brandModel,
				String problemDescription, Date requestDate, Date preferredDate, String assignedTechnician,
				Date visitDate, String visitSlot, BigDecimal serviceCharge, String resolutionRemarks, String status) {
			
			this.requestId = requestId;
			this.customerId = customerId;
			this.applianceType = applianceType;
			this.brandModel = brandModel;
			this.problemDescription = problemDescription;
			this.requestDate = requestDate;
			this.preferredDate = preferredDate;
			this.assignedTechnician = assignedTechnician;
			this.visitDate = visitDate;
			this.visitSlot = visitSlot;
			this.serviceCharge = serviceCharge;
			this.resolutionRemarks = resolutionRemarks;
			this.status = status;
		}
		public int getRequestId() {
			return requestId;
		}
		public void setRequestId(int requestId) {
			this.requestId = requestId;
		}
		public String getCustomerId() {
			return customerId;
		}
		public void setCustomerId(String customerId) {
			this.customerId = customerId;
		}
		public String getApplianceType() {
			return applianceType;
		}
		public void setApplianceType(String applianceType) {
			this.applianceType = applianceType;
		}
		public String getBrandModel() {
			return brandModel;
		}
		public void setBrandModel(String brandModel) {
			this.brandModel = brandModel;
		}
		public String getProblemDescription() {
			return problemDescription;
		}
		public void setProblemDescription(String problemDescription) {
			this.problemDescription = problemDescription;
		}
		public java.sql.Date getRequestDate() {
			return requestDate;
		}
		public void setRequestDate(java.sql.Date requestDate) {
			this.requestDate = requestDate;
		}
		public java.sql.Date getPreferredDate() {
			return preferredDate;
		}
		public void setPreferredDate(java.sql.Date preferredDate) {
			this.preferredDate = preferredDate;
		}
		public String getAssignedTechnician() {
			return assignedTechnician;
		}
		public void setAssignedTechnician(String assignedTechnician) {
			this.assignedTechnician = assignedTechnician;
		}
		public java.sql.Date getVisitDate() {
			return visitDate;
		}
		public void setVisitDate(java.sql.Date visitDate) {
			this.visitDate = visitDate;
		}
		public String getVisitSlot() {
			return visitSlot;
		}
		public void setVisitSlot(String visitSlot) {
			this.visitSlot = visitSlot;
		}
		public java.math.BigDecimal getServiceCharge() {
			return serviceCharge;
		}
		public void setServiceCharge(java.math.BigDecimal serviceCharge) {
			this.serviceCharge = serviceCharge;
		}
		public String getResolutionRemarks() {
			return resolutionRemarks;
		}
		public void setResolutionRemarks(String resolutionRemarks) {
			this.resolutionRemarks = resolutionRemarks;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
        
        
}
