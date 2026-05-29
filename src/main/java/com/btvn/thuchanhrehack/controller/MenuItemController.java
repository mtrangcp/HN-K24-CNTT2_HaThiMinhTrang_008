package com.btvn.thuchanhrehack.controller;

import com.btvn.thuchanhrehack.model.dto.request.MenuItemPathRequest;
import com.btvn.thuchanhrehack.model.dto.request.MenuItemRequest;
import com.btvn.thuchanhrehack.model.dto.response.ApiDataResponse;
import com.btvn.thuchanhrehack.model.dto.response.MenuItemResponse;
import com.btvn.thuchanhrehack.service.MenuItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/menuItem")
@RequiredArgsConstructor
public class MenuItemController {
    private final MenuItemService service;

    @PostMapping
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> createMenuItem(
            @Valid @RequestBody MenuItemRequest request) {
        MenuItemResponse response = service.createMenuItem(request);
        return ResponseEntity.ok(ApiDataResponse.success(response, "Thêm mới menuItem thành công"));
    }

    @GetMapping
    public ResponseEntity<ApiDataResponse<Page<MenuItemResponse>>> getAllMenuItem(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "3") int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        Page<MenuItemResponse> response = service.getAllMenuItems(search, pageable);
        return ResponseEntity.ok(ApiDataResponse.success(response, "Lấy danh sách menuItem thành công"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> getMenuItemById(
            @PathVariable Long id
    ) {
        MenuItemResponse response = service.getMenuItemById(id);
        return ResponseEntity.ok(ApiDataResponse.success(response, "Lấy thành công thông tin meniItem id: " + id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemRequest request) {
        MenuItemResponse response = service.updateMenuItem(id, request);
        return ResponseEntity.ok(ApiDataResponse.success(response, "Cập nhật toàn bộ thông tin menuItem thành công"));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<MenuItemResponse>> patchMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemPathRequest request) {
        MenuItemResponse response = service.patchMenuItem(id, request);
        return ResponseEntity.ok(ApiDataResponse.success(response, "Cập nhật một phần thông tin menuItem thành công"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> deleteMenuItem(@PathVariable Long id) {
        service.deleteMenuItem(id);
        return ResponseEntity.ok(ApiDataResponse.success(null, "Xóa menuItem thành công!(soft)"));
    }
}
