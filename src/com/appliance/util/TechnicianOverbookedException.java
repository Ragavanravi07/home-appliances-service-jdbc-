package com.appliance.util;

public class TechnicianOverbookedException extends Exception{
	public String toString() {
		return "Exception:technician is already \r\n"
				+ "assigned to another \r\n"
				+ "request during the same \r\n"
				+ "visit date and slot";
	}
}
