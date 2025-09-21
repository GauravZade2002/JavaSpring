package in.nbc.beans;

import java.io.Serializable;
public class Teller implements Serializable {

    private static final long serialVersionUID = 1L; // recommended for Serializable
    private String tellerId;
    private String tellerName;
    private TellerDetails tellerdetails;
	public void setTellerId(String tellerId) {
		this.tellerId = tellerId;
	}
	public void setTellerName(String tellerName) {
		this.tellerName = tellerName;
	}
	public void setTellerdetails(TellerDetails tellerdetails) {
		this.tellerdetails = tellerdetails;
	}
    
}
