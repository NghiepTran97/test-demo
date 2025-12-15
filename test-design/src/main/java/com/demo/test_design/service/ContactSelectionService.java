package com.demo.test_design.service;

import org.springframework.http.ResponseEntity;

import com.demo.test_design.dto.request.SearchRequestDTO;
import com.demo.test_design.dto.response.InitResponseDTO;

public interface ContactSelectionService {

    public InitResponseDTO getInitialData();

    public ResponseEntity<?> searchContacts(SearchRequestDTO request);
}
