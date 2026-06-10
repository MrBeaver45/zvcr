package com.example.zvcr.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Модель запроса для создания или обновления книги")
public class CreateBookRequestDto {

    @Schema(description = "Название книги", example = "Clean Code", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @Schema(description = "Автор книги", example = "Robert C. Martin", requiredMode = Schema.RequiredMode.REQUIRED)
    private String author;

    @Schema(description = "Цена книги в национальной валюте", example = "45.50")
    private double price;
}