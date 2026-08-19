package com.devjoint.librarymanagementsystem.controller;

import com.devjoint.librarymanagementsystem.dto.request.BookRequestDto;
import com.devjoint.librarymanagementsystem.dto.response.BookResponseDto;
import com.devjoint.librarymanagementsystem.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Tag(
        name = "Books",
        description = "Endpoints for managing books"
)
public class BookController {

    private final BookService bookService;

    @Operation(
            summary = "Create a new book",
            description = "Creates a new book and associates it with an existing author."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Book created successfully",
                    content = @Content(
                            schema = @Schema(implementation = BookResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Author not found"
            )
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponseDto createBook(
            @Valid @RequestBody BookRequestDto requestDto) {

        return bookService.createBook(requestDto);
    }

    @Operation(
            summary = "Get book by ID",
            description = "Returns detailed information about a specific book."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Book found",
                    content = @Content(
                            schema = @Schema(implementation = BookResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            )
    })
    @GetMapping("/{id}")
    public BookResponseDto getBookById(

            @Parameter(
                    description = "Unique identifier of the book",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return bookService.getBookById(id);
    }

    @Operation(
            summary = "Get all books",
            description = "Returns a paginated and sorted list of books."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid pagination or sorting parameters"
            )
    })
    @GetMapping
    public Page<BookResponseDto> getAllBooks(

            @Parameter(
                    description = "Page number (zero-based)",
                    example = "0"
            )
            @RequestParam(defaultValue = "0") int page,

            @Parameter(
                    description = "Number of books per page",
                    example = "5"
            )
            @RequestParam(defaultValue = "5") int size,

            @Parameter(
                    description = "Field used for sorting",
                    example = "title"
            )
            @RequestParam(defaultValue = "id") String sortBy,

            @Parameter(
                    description = "Sorting direction",
                    example = "asc"
            )
            @RequestParam(defaultValue = "asc") String sortDirection) {

        return bookService.getAllBooks(
                page,
                size,
                sortBy,
                sortDirection
        );
    }

    @Operation(
            summary = "Update a book",
            description = "Updates the information of an existing book."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Book updated successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book or author not found"
            )
    })
    @PutMapping("/{id}")
    public BookResponseDto updateBook(

            @Parameter(
                    description = "Unique identifier of the book",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,

            @Valid @RequestBody BookRequestDto requestDto) {

        return bookService.updateBook(id, requestDto);
    }

    @Operation(
            summary = "Delete a book",
            description = "Deletes an existing book by its ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Book deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found"
            )
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(

            @Parameter(
                    description = "Unique identifier of the book",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        bookService.deleteBook(id);
    }

    @Operation(
            summary = "Search books by title",
            description = "Searches books by title with pagination and sorting."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Search results retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid search or pagination parameters"
            )
    })
    @GetMapping("/search")
    public Page<BookResponseDto> searchBooksByTitle(

            @Parameter(
                    description = "Part or full title of the book",
                    example = "Clean Code",
                    required = true
            )
            @RequestParam String title,

            @Parameter(
                    description = "Page number (zero-based)",
                    example = "0"
            )
            @RequestParam(defaultValue = "0") int page,

            @Parameter(
                    description = "Number of books per page",
                    example = "5"
            )
            @RequestParam(defaultValue = "5") int size,

            @Parameter(
                    description = "Field used for sorting",
                    example = "title"
            )
            @RequestParam(defaultValue = "id") String sortBy,

            @Parameter(
                    description = "Sorting direction",
                    example = "asc"
            )
            @RequestParam(defaultValue = "asc") String sortDirection) {

        return bookService.searchBooksByTitle(
                title,
                page,
                size,
                sortBy,
                sortDirection
        );
    }

    @Operation(
            summary = "Get available books",
            description = "Returns all books that are currently available."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Available books retrieved successfully"
    )
    @GetMapping("/available")
    public List<BookResponseDto> getAvailableBooks() {

        return bookService.getAvailableBooks();
    }

    @Operation(
            summary = "Get books published after a specific year",
            description = "Returns books whose publication year is greater than or equal to the specified year."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid publication year"
            )
    })
    @GetMapping("/published-after/{year}")
    public List<BookResponseDto> getBooksPublishedAfter(

            @Parameter(
                    description = "Publication year",
                    example = "2020",
                    required = true
            )
            @PathVariable Integer year) {

        return bookService.getBooksPublishedAfter(year);
    }

    @Operation(
            summary = "Get books by publication year",
            description = "Returns books published in the specified year."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid publication year"
            )
    })
    @GetMapping("/publication-year/{year}")
    public List<BookResponseDto> getBooksByPublicationYear(

            @Parameter(
                    description = "Publication year",
                    example = "2024",
                    required = true
            )
            @PathVariable Integer year) {

        return bookService.getBooksByPublicationYear(year);
    }

    @Operation(
            summary = "Filter books",
            description = "Filters books by title, publication year and availability with pagination and sorting."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Filtered books retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid filter, pagination or sorting parameters"
            )
    })
    @GetMapping("/filter")
    public Page<BookResponseDto> filterBooks(

            @Parameter(
                    description = "Book title filter",
                    example = "Java"
            )
            @RequestParam(required = false) String title,

            @Parameter(
                    description = "Publication year filter",
                    example = "2020"
            )
            @RequestParam(required = false) Integer year,

            @Parameter(
                    description = "Availability filter",
                    example = "true"
            )
            @RequestParam(required = false) Boolean available,

            @Parameter(
                    description = "Page number (zero-based)",
                    example = "0"
            )
            @RequestParam(defaultValue = "0") int page,

            @Parameter(
                    description = "Number of books per page",
                    example = "5"
            )
            @RequestParam(defaultValue = "5") int size,

            @Parameter(
                    description = "Field used for sorting",
                    example = "title"
            )
            @RequestParam(defaultValue = "id") String sortBy,

            @Parameter(
                    description = "Sorting direction",
                    example = "asc"
            )
            @RequestParam(defaultValue = "asc") String sortDirection) {

        return bookService.filterBooks(
                title,
                year,
                available,
                page,
                size,
                sortBy,
                sortDirection
        );
    }

    @Operation(
            summary = "Get books with author and loans",
            description = "Retrieves books together with their associated author and loan information using EntityGraph."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Books with author and loan information retrieved successfully"
    )
    @GetMapping("/entity-graph")
    public List<BookResponseDto> getAllBooksWithAuthorAndLoans() {

        return bookService.getAllBooksWithAuthorAndLoans();
    }
}