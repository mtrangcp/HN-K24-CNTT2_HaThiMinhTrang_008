package com.btvn.thuchanhrehack.model.dto.request;

import com.btvn.thuchanhrehack.model.entity.MenuItemStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MenuItemRequest {

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @NotBlank(message = "Thể loại không được để trống")
    private String category;

    @NotNull(message = "Giá không được để trống")
    @Min(value = 1, message = "Giá bán phải lớn hơn 0")
    private Double price;

    @NotNull(message = "Trạng thái item không được để trống")
    private MenuItemStatus status;
}
