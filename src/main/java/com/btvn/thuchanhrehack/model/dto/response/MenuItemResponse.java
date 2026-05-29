package com.btvn.thuchanhrehack.model.dto.response;

import com.btvn.thuchanhrehack.model.entity.MenuItemStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class MenuItemResponse {
    private Long id;

    private String name;

    private String category;

    private Double price;
    private MenuItemStatus status = MenuItemStatus.AVAILABLE;

}
