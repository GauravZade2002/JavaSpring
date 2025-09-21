package com.NBC.beans;

public class Teller {
	int tellerid;
	String tellername;
	int usertype;
	int capability;
	public int getTellerid() {
		return tellerid;
	}
	public void setTellerid(int tellerid) {
		this.tellerid = tellerid;
	}
	public String getTellername() {
		return tellername;
	}
	public void setTellername(String tellername) {
		this.tellername = tellername;
	}
	public int getUsertype() {
		return usertype;
	}
	public void setUsertype(int usertype) {
		this.usertype = usertype;
	}
	public int getCapability() {
		return capability;
	}
	public void setCapability(int capability) {
		this.capability = capability;
	}
	@Override
	public String toString() {
		return "Teller [tellerid=" + tellerid + ", tellername=" + tellername + ", usertype=" + usertype
				+ ", capability=" + capability + "]";
	}
	
	
}
