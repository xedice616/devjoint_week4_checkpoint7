package com.devjoint.librarymanagementsystem.controller;

import com.devjoint.librarymanagementsystem.dto.request.LoanRequestDto;
import com.devjoint.librarymanagementsystem.dto.response.LoanResponseDto;
import com.devjoint.librarymanagementsystem.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
@Tag(
        name = "Loans",
        description = "Endpoints for managing book loans"
)
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new loan",
            description = "Creates a new book loan for a library member."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Loan created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid loan data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book or member not found"
            )
    })
    public LoanResponseDto createLoan(
            @Valid @RequestBody LoanRequestDto requestDto) {

        return loanService.createLoan(requestDto);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get loan by ID",
            description = "Returns a loan by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Loan found successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Loan not found"
            )
    })
    public LoanResponseDto getLoanById(

            @Parameter(
                    description = "Unique identifier of the loan",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return loanService.getLoanById(id);
    }

    @GetMapping
    @Operation(
            summary = "Get all loans",
            description = "Returns a paginated and sorted list of book loans."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Loans retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid pagination or sorting parameters"
            )
    })
    public Page<LoanResponseDto> getAllLoans(

            @Parameter(
                    description = "Page number (zero-based)",
                    example = "0"
            )
            @RequestParam(defaultValue = "0") int page,

            @Parameter(
                    description = "Number of loans per page",
                    example = "5"
            )
            @RequestParam(defaultValue = "5") int size,

            @Parameter(
                    description = "Field used for sorting",
                    example = "id"
            )
            @RequestParam(defaultValue = "id") String sortBy,

            @Parameter(
                    description = "Sorting direction",
                    example = "asc"
            )
            @RequestParam(defaultValue = "asc") String sortDirection) {

        return loanService.getAllLoans(
                page,
                size,
                sortBy,
                sortDirection
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a loan",
            description = "Updates an existing book loan by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Loan updated successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid loan data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Loan, book or member not found"
            )
    })
    public LoanResponseDto updateLoan(

            @Parameter(
                    description = "Unique identifier of the loan",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,

            @Valid @RequestBody LoanRequestDto requestDto) {

        return loanService.updateLoan(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a loan",
            description = "Deletes an existing loan by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Loan deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Loan not found"
            )
    })
    public void deleteLoan(

            @Parameter(
                    description = "Unique identifier of the loan",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        loanService.deleteLoan(id);
    }
}