package com.demo.test_design.dto.request;

import java.util.List;

import lombok.Data;

@Data
public class SearchRequestDTO {
    private String contactName;
    private String contactKana;
    private String telNo;
    private String url;
    private List<String> regionCodes;
    private boolean forceSearch;
}
