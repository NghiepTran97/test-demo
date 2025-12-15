package com.demo.test_design.dto.response;

import java.util.List;

import lombok.Data;

@Data
public class InitResponseDTO {
    private List<RegionDTO> regions;

    @Data
    public static class RegionDTO {
        private String regionCode;
        private String regionName;
    }
}
