package com.ckyc.enquiry.CKYC;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "ckyc_details")
public class CKYCDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String ckycNumber;
    private String fullName;
    private String dob;
    private String mobile;
    private String pan;
    private String address;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCkycNumber() {
		return ckycNumber;
	}
	public void setCkycNumber(String ckycNumber) {
		this.ckycNumber = ckycNumber;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
    
}

