package in.nbc.beans;

import java.io.Serializable;

public class TellerDetails implements Serializable {
	private int userType;
	private int usercapability;
	private int def_pass;
	private String name;
	public void setUserType(int userType) {
		this.userType = userType;
	}
	public void setUsercapability(int usercapability) {
		this.usercapability = usercapability;
	}
	public void setDef_pass(int def_pass) {
		this.def_pass = def_pass;
	}
	public void setName(String name) {
		this.name = name;
	}
}
