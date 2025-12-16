package com.ckyc.enquiry.CKYC;


import lombok.Data;

@Data
public class EncryptedRequest {
    private String encryptedData;
    private String digitalSignature;
	public String getEncryptedData() {
		return encryptedData;
	}
	public void setEncryptedData(String encryptedData) {
		this.encryptedData = encryptedData;
	}
	public String getDigitalSignature() {
		return digitalSignature;
	}
	public void setDigitalSignature(String digitalSignature) {
		this.digitalSignature = digitalSignature;
	}
    
}



