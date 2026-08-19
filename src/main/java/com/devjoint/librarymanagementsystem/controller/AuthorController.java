package com.devjoint.librarymanagementsystem.controller;

import com.devjoint.librarymanagementsystem.dto.request.AuthorRequestDto;
import com.devjoint.librarymanagementsystem.dto.response.AuthorResponseDto;
import com.devjoint.librarymanagementsystem.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
@Tag(
        name = "Authors",
        description = "Endpoints for managing authors"
)
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new author",
            description = "Creates a new author and returns the created author's information."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Author created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid author data")
    })
    public AuthorResponseDto createAuthor(
            @Valid @RequestBody AuthorRequestDto requestDto) {

        return authorService.createAuthor(requestDto);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get author by ID",
            description = "Returns an author by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Author found successfully"),
            @ApiResponse(responseCode = "404", description = "Author not found")
    })
    public AuthorResponseDto getAuthorById(
            @PathVariable Long id) {

        return authorService.getAuthorById(id);
    }

    @GetMapping
    @Operation(
            summary = "Get all authors",
            description = "Returns a paginated and sorted list of authors."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Authors retrieved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid pagination or sorting parameters")
    })
    public Page<AuthorResponseDto> getAllAuthors(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String sortDirection) {

        return authorService.getAllAuthors(
                page,
                size,
                sortBy,
                sortDirection
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an author",
            description = "Updates an existing author by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Author updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid author data"),
            @ApiResponse(responseCode = "404", description = "Author not found")
    })
    public AuthorResponseDto updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody AuthorRequestDto requestDto) {

        return authorService.updateAuthor(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete an author",
            description = "Deletes an author by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Author deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Author not found")
    })
    public void deleteAuthor(
            @PathVariable Long id) {

        authorService.deleteAuthor(id);
    }
}