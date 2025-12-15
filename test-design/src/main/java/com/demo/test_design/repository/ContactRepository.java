package com.demo.test_design.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.demo.test_design.dto.response.ContactResponseDTO;
import com.demo.test_design.entity.ContactEntity;

public interface ContactRepository extends JpaRepository<ContactEntity, String> {

    /**
     * 1. HÀM COUNT: Đếm số lượng bản ghi thỏa mãn điều kiện tìm kiếm.
     * Logic: Dùng LIKE cho Tên/Kana/SĐT/URL, dùng IN cho list Region Codes.
     * Lưu ý: Tên trường trong @Query phải khớp với ContactEntity.
     */
    @Query("SELECT COUNT(c) FROM ContactEntity c WHERE " +
           "(:refNm IS NULL OR c.refNm LIKE CONCAT(:refNm, '%')) AND " +
           "(:refKn IS NULL OR c.refKn LIKE CONCAT(:refKn, '%')) AND " +
           "(:telNo IS NULL OR c.telNo LIKE CONCAT(:telNo, '%')) AND " +
           "(:urlAddress IS NULL OR c.urlAddress LIKE CONCAT('%', :urlAddress, '%')) AND " +
           "(:regionCodes IS NULL OR :regionCodes IS EMPTY OR c.regionCd IN :regionCodes)")
    long countByConditions(
        @Param("refNm") String refNm,
        @Param("refKn") String refKn,
        @Param("telNo") String telNo,
        @Param("urlAddress") String urlAddress,
        @Param("regionCodes") List<String> regionCodes
    );

    /**
     * 2. HÀM SEARCH: Lấy dữ liệu chi tiết, bao gồm cả tên Tỉnh và tên Vùng.
     * Sử dụng Constructor Expression (NEW com.yourproject.dto.ContactResultDTO)
     * để đổ dữ liệu từ các Entity Join vào DTO.
     * Giả định: Đã định nghĩa Entity PrefectureEntity và RegionEntity.
     */
    @Query("SELECT NEW  com.demo.test_design.dto.response.ContactResponseDTO(" +
           "c.refCd, c.refNm, c.refKn, c.telNo, p.prefectureNm, r.regionNm, c.urlAddress) " +
           "FROM ContactEntity c " +
           "LEFT JOIN PrefectureEntity p ON c.prefectureCd = p.prefectureCd " +
           "LEFT JOIN RegionEntity r ON c.regionCd = r.regionCd " +
           "WHERE " +
           "(:refNm IS NULL OR c.refNm LIKE CONCAT(:refNm, '%')) AND " +
           "(:refKn IS NULL OR c.refKn LIKE CONCAT(:refKn, '%')) AND " +
           "(:telNo IS NULL OR c.telNo LIKE CONCAT(:telNo, '%')) AND " +
           "(:urlAddress IS NULL OR c.urlAddress LIKE CONCAT('%', :urlAddress, '%')) AND " +
           "(:regionCodes IS NULL OR :regionCodes IS EMPTY OR c.regionCd IN :regionCodes) " +
           "ORDER BY c.refCd ASC")
    List<ContactResponseDTO> searchByConditions(
        @Param("refNm") String refNm,
        @Param("refKn") String refKn,
        @Param("telNo") String telNo,
        @Param("urlAddress") String urlAddress,
        @Param("regionCodes") List<String> regionCodes
    );
}
