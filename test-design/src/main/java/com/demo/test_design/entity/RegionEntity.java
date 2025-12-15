package com.demo.test_design.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "M_REGION") 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegionEntity {

    @Id
    @Column(name = "region_cd", length = 20)
    private String regionCd;


    @Column(name = "region_nm", nullable = false, length = 100)
    private String regionNm;


    @Column(name = "use_type", length = 20)
    private String useType;

    @Column(name = "delete_flg", nullable = false)
    private boolean deleteFlg;
    
}