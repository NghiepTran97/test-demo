package com.demo.test_design.dto.response;

import lombok.Data;

@Data
public class ContactResponseDTO {
    private String refCd;
    private String refNm;
    private String refKn;
    private String telNo;
    
    private String prefectureNm;
    private String regionNm;
    private String urlAddresses;
}
