package com.btvn.thuchanhrehack.service;

import com.btvn.thuchanhrehack.exception.ResourceNotFoundException;
import com.btvn.thuchanhrehack.model.dto.request.MenuItemPathRequest;
import com.btvn.thuchanhrehack.model.dto.request.MenuItemRequest;
import com.btvn.thuchanhrehack.model.dto.response.MenuItemResponse;
import com.btvn.thuchanhrehack.model.entity.MenuItem;
import com.btvn.thuchanhrehack.model.entity.MenuItemStatus;
import com.btvn.thuchanhrehack.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService{
    private final MenuItemRepository menuItemRepository;

    @Override
    @Transactional
    public MenuItemResponse createMenuItem(MenuItemRequest request) {
        MenuItem menuItem = MenuItem.builder()
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .status(request.getStatus())
                .isDeleted(false)
                .build();
        MenuItem saved =  menuItemRepository.save(menuItem);
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MenuItemResponse> getAllMenuItems(String search, Pageable pageable) {
        return menuItemRepository.searchMenuItems(search, pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional
    public MenuItemResponse updateMenuItem(Long id, MenuItemRequest request) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy menuItem với ID: " + id));

        menuItem.setName(request.getName());
        menuItem.setCategory(request.getCategory());
        menuItem.setPrice(request.getPrice());
        menuItem.setStatus(request.getStatus());

        return mapToResponse(menuItemRepository.save(menuItem));
    }

    @Override
    @Transactional
    public MenuItemResponse patchMenuItem(Long id, MenuItemPathRequest request) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy menuItem với ID: " + id));

        if (request.getName() != null && !request.getName().isBlank()) {
            menuItem.setName(request.getName());
        }
        if (request.getCategory() != null && !request.getCategory().isBlank()) {
            menuItem.setCategory(request.getCategory());
        }
        if (request.getPrice() != null) {
            menuItem.setPrice(request.getPrice());
        }
        if (request.getStatus() != null) {
            menuItem.setStatus(request.getStatus());
        }

        return mapToResponse(menuItemRepository.save(menuItem));
    }

    @Override
    public MenuItemResponse getMenuItemById(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy menuItem với ID: " + id));

        return mapToResponse(menuItem);
    }

    @Override
    @Transactional
    public MenuItemResponse deleteMenuItem(Long id) {
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy menuItem với ID: " + id));
        menuItem.setIsDeleted(true);
        menuItem.setStatus(MenuItemStatus.OUT_OF_STOCK);
        return mapToResponse(menuItemRepository.save(menuItem));
    }

    private MenuItemResponse mapToResponse(MenuItem menuItem) {
        return MenuItemResponse.builder()
                .id(menuItem.getId())
                .name(menuItem.getName())
                .category(menuItem.getCategory())
                .price(menuItem.getPrice())
                .status(menuItem.getStatus())
                .build();
    }
}
