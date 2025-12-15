package com.demo.test_design.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "M_CONTACT") 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactEntity {

    @Id
    @Column(name = "ref_cd", length = 20)
    private String refCd;

    @Column(name = "ref_nm", nullable = false, length = 100)
    private String refNm;

    @Column(name = "ref_kn", length = 200)
    private String refKn;

    @Column(name = "tel_no", length = 13)
    private String telNo;

    @Column(name = "prefecture_cd", length = 20)
    private String prefectureCd;
    
    @Column(name = "region_cd", length = 20)
    private String regionCd;

    @Column(name = "url_address", length = 256)
    private String urlAddress;
    
}