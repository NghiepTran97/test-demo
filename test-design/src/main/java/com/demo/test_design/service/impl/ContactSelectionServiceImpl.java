package com.demo.test_design.service.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.demo.test_design.dto.request.SearchRequestDTO;
import com.demo.test_design.dto.response.InitResponseDTO;
import com.demo.test_design.service.ContactSelectionService;

@Service
public class ContactSelectionServiceImpl implements ContactSelectionService{

    @Override
    public InitResponseDTO getInitialData() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getInitialData'");
    }

    @Override
    public ResponseEntity<?> searchContacts(SearchRequestDTO request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchContacts'");
    }
    
}
