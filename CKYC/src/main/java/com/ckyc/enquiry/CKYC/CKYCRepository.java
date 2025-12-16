package com.ckyc.enquiry.CKYC;


import org.springframework.data.jpa.repository.JpaRepository;


public interface CKYCRepository extends JpaRepository<CKYCDetails, Integer> {
    CKYCDetails findByCkycNumber(String ckycNumber);
}

