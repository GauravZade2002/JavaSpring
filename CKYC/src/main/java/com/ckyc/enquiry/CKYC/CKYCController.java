package com.ckyc.enquiry.CKYC;



import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ckyc")
public class CKYCController {

    private final CKYCService service;

    public CKYCController(CKYCService service) {
        this.service = service;
    }

    @PostMapping("/enquiry")
    public EncryptedResponse enquiry(@RequestBody EncryptedRequest encReq) {

        EncryptedResponse resp = new EncryptedResponse();

        try {
            // Step 1: Decrypt data
            String decryptedJson = AESUtil.decrypt(encReq.getEncryptedData());

            // Step 2: (Optional) Verify Digital Signature using PublicKey
            // boolean verified = RSASignatureUtil.verify(decryptedJson, encReq.getDigitalSignature(), publicKey);

            // Extract CKYC number
            String ckycNumber = decryptedJson.replace("\"", "");

            CKYCDetails details = service.getByCkycNumber(ckycNumber);

            if (details == null) {
                resp.setErrorCode("CKYC_NOT_FOUND");
                resp.setMessage("No CKYC record found");
                return resp;
            }

            // Convert data to JSON manually or via ObjectMapper
            String jsonResponse = 
                "{\"name\":\"" + details.getFullName() + "\", \"pan\":\"" + details.getPan() + "\"}";

            // Step 3: Encrypt response
            String encrypted = AESUtil.encrypt(jsonResponse);

            resp.setEncryptedData(encrypted);

            // Step 4: Sign Response
            // resp.setDigitalSignature(RSASignatureUtil.sign(jsonResponse, privateKey));

            resp.setErrorCode("000");
            resp.setMessage("SUCCESS");

        } catch (Exception e) {
            resp.setErrorCode("500");
            resp.setMessage("Error: " + e.getMessage());
        }

        return resp;
    }
}

