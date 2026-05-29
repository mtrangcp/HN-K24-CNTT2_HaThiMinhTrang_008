package com.btvn.thuchanhrehack.model.dto.request;

import com.btvn.thuchanhrehack.model.entity.MenuItemStatus;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class MenuItemPathRequest {
    private String name;
    private String category;

    @Min(value = 1, message = "Giá bán phải lớn hơn 0")
    private Double price;

    private MenuItemStatus status;
}
