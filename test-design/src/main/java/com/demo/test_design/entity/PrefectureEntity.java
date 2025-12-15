package com.demo.test_design.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "M_PREFECTURE") 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrefectureEntity {

    @Id
    @Column(name = "prefecture_cd", length = 20)
    private String prefectureCd;

    @Column(name = "prefecture_nm", nullable = false, length = 100)
    private String prefectureNm;

}
