package com.demo.test_design.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.test_design.dto.request.SearchRequestDTO;
import com.demo.test_design.dto.response.InitResponseDTO;
import com.demo.test_design.service.ContactSelectionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/purchase/event_entry/event_info/ajax")
@RequiredArgsConstructor
public class RefSelectRestController {

    private final ContactSelectionService service;

    /**
     * API 1: Khởi tạo màn hình (Load danh sách Region cho checkbox)
     * * Tương ứng với: ajax問合せ先選択_初期表示
     * URL: POST /purchase/event_entry/event_info/ajax/ref_select_load
     *
     * @return ResponseEntity<InitResponseDTO> chứa danh sách các khu vực Core.
     */
    @PostMapping("/ref_select_load")
    public ResponseEntity<InitResponseDTO> refSelectLoad() {
        InitResponseDTO response = service.getInitialData();
        return ResponseEntity.ok(response);
    }

    /**
     * API 2: Tìm kiếm Liên hệ
     * * URL giả định: POST /purchase/event_entry/event_info/ajax/ref_select_search
     * (Sử dụng tên hợp lý nhất cho luồng tìm kiếm)
     *
     * @param request DTO chứa các tiêu chí tìm kiếm (Tên, Kana, Vùng, SĐT, URL).
     * @return ResponseEntity<?> chứa List kết quả (200 OK), hoặc thông báo lỗi (400 Bad Request), 
     * hoặc thông báo cảnh báo xác nhận (202 Accepted).
     */
    @PostMapping("/ref_select_search")
    public ResponseEntity<?> searchContacts(@RequestBody SearchRequestDTO request) {
        return service.searchContacts(request);
    }
}
