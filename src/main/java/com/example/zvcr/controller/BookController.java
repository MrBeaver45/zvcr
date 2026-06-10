package com.example.zvcr.controller;

import com.example.zvcr.dto.BookDto;
import com.example.zvcr.dto.CreateBookRequestDto;
import com.example.zvcr.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Управление Книгами", description = "Набор CRUD-эндпоинтов для работы с каталогом книг")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @Operation(summary = "Создать новую книгу", description = "Принимает данные книги, сохраняет их в базу данных и возвращает созданный объект.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Книга успешно добавлена в каталог"),
            @ApiResponse(responseCode = "400", description = "Переданы неверные параметры запроса")
    })
    public ResponseEntity<BookDto> createBook(@RequestBody CreateBookRequestDto requestDto) {
        BookDto createdBook = bookService.createBook(requestDto);
        return ResponseEntity.ok(createdBook);
    }

    @GetMapping
    @Operation(summary = "Получить весь список книг", description = "Возвращает упорядоченный массив всех доступных книг в базе данных.")
    @ApiResponse(responseCode = "200", description = "Список книг успешно получен")
    public ResponseEntity<List<BookDto>> getAllBooks() {
        List<BookDto> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Найти книгу по её уникальному ID", description = "Принимает идентификатор пути (path variable) и возвращает соответствующую книгу.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Книга найдена"),
            @ApiResponse(responseCode = "404", description = "Книга с таким идентификатором отсутствует")
    })
    public ResponseEntity<BookDto> getBookById(
            @Parameter(description = "Уникальный ID книги", example = "1") @PathVariable Long id) {
        BookDto book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить существующую книгу по ID", description = "Позволяет полностью изменить параметры существующей записи по её идентификатору.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Данные книги успешно обновлены"),
            @ApiResponse(responseCode = "404", description = "Книга для обновления не найдена")
    })
    public ResponseEntity<BookDto> updateBook(
            @Parameter(description = "ID книги для редактирования", example = "1") @PathVariable Long id,
            @RequestBody CreateBookRequestDto requestDto) {
        BookDto updatedBook = bookService.updateBook(id, requestDto);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить книгу из каталога", description = "Безвозвратно удаляет запись о книге по переданному ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Книга успешно удалена"),
            @ApiResponse(responseCode = "404", description = "Книга для удаления не найдена")
    })
    public ResponseEntity<Void> deleteBook(
            @Parameter(description = "ID книги для удаления", example = "1") @PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}