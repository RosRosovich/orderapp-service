package com.example.orderapp.dto.request;

import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class PageRequest {
    @Min(value = 1, message = "Номер страницы не может быть меньше 1")
    private Integer page = 1;

    @Min(value = 1, message = "Размер страницы не может быть меньше 1")
    private Integer size = 20;

    public Integer getPageable() {
        return page - 1;
    }
}