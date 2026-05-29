package com.btvn.thuchanhrehack.service;

import com.btvn.thuchanhrehack.model.dto.request.MenuItemPathRequest;
import com.btvn.thuchanhrehack.model.dto.request.MenuItemRequest;
import com.btvn.thuchanhrehack.model.dto.response.MenuItemResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MenuItemService {
    MenuItemResponse createMenuItem(MenuItemRequest request);
    Page<MenuItemResponse> getAllMenuItems(String search, Pageable pageable);
    MenuItemResponse updateMenuItem(Long id, MenuItemRequest request);
    MenuItemResponse patchMenuItem(Long id, MenuItemPathRequest request);
    MenuItemResponse getMenuItemById(Long id);
    MenuItemResponse deleteMenuItem(Long id);

}
