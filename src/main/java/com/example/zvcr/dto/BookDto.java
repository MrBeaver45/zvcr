package com.example.zvcr.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Модель ответа с данными о книге")
public class BookDto {

    @Schema(description = "Уникальный системный идентификатор книги", example = "1")
    private Long id;

    @Schema(description = "Название книги", example = "Clean Code")
    private String title;

    @Schema(description = "Автор книги", example = "Robert C. Martin")
    private String author;

    @Schema(description = "Цена книги", example = "45.50")
    private double price;
}