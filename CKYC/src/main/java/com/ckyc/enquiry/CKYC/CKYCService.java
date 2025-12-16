package com.ckyc.enquiry.CKYC;



import org.springframework.stereotype.Service;


@Service
public class CKYCService {

    private final CKYCRepository repo;

    public CKYCService(CKYCRepository repo) {
        this.repo = repo;
    }

    public CKYCDetails getByCkycNumber(String ckyc) {
        return repo.findByCkycNumber(ckyc);
    }
}

