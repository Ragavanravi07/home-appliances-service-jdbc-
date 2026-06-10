package com.appliance.util;

public class ActiveRequestsExistException extends Exception{
	public String toString() {
		return "Exception:attempting to delete \r\n"
				+ "a customer record that still \r\n"
				+ "has OPEN \r\n"
				+ "(LOGGED/ASSIGNED)";
	}
}
