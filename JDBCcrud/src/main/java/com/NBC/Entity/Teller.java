package com.NBC.Entity;

public class Teller {
	int teller_id;
	String teller_name;
	int usertpe;
	int capable;
	public int getTeller_id() {
		return teller_id;
	}
	public void setTeller_id(int teller_id) {
		this.teller_id = teller_id;
	}
	public String getTeller_name() {
		return teller_name;
	}
	public void setTeller_name(String teller_name) {
		this.teller_name = teller_name;
	}
	public int getUsertpe() {
		return usertpe;
	}
	public void setUsertpe(int usertpe) {
		this.usertpe = usertpe;
	}
	public int getCapable() {
		return capable;
	}
	public void setCapable(int capable) {
		this.capable = capable;
	}
	@Override
	public String toString() {
		return "[teller_id=" + teller_id + ", teller_name=" + teller_name + ", usertpe=" + usertpe + ", capable="
				+ capable + "]";
	}
	
	

}
