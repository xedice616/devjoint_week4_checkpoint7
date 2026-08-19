package com.devjoint.librarymanagementsystem.controller;

import com.devjoint.librarymanagementsystem.dto.request.MemberRequestDto;
import com.devjoint.librarymanagementsystem.dto.response.MemberResponseDto;
import com.devjoint.librarymanagementsystem.service.MemberService;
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
@RequestMapping("/api/members")
@RequiredArgsConstructor
@Tag(
        name = "Members",
        description = "Endpoints for managing library members"
)
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new member",
            description = "Creates a new library member and returns the created member's information."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Member created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid member data"
            )
    })
    public MemberResponseDto createMember(
            @Valid @RequestBody MemberRequestDto requestDto) {

        return memberService.createMember(requestDto);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get member by ID",
            description = "Returns a library member by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Member found successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Member not found"
            )
    })
    public MemberResponseDto getMemberById(

            @Parameter(
                    description = "Unique identifier of the member",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        return memberService.getMemberById(id);
    }

    @GetMapping
    @Operation(
            summary = "Get all members",
            description = "Returns a paginated and sorted list of library members."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Members retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid pagination or sorting parameters"
            )
    })
    public Page<MemberResponseDto> getAllMembers(

            @Parameter(
                    description = "Page number (zero-based)",
                    example = "0"
            )
            @RequestParam(defaultValue = "0") int page,

            @Parameter(
                    description = "Number of members per page",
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

        return memberService.getAllMembers(
                page,
                size,
                sortBy,
                sortDirection
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update a member",
            description = "Updates an existing library member by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Member updated successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid member data"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Member not found"
            )
    })
    public MemberResponseDto updateMember(

            @Parameter(
                    description = "Unique identifier of the member",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,

            @Valid @RequestBody MemberRequestDto requestDto) {

        return memberService.updateMember(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a member",
            description = "Deletes an existing library member by the specified ID."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Member deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Member not found"
            )
    })
    public void deleteMember(

            @Parameter(
                    description = "Unique identifier of the member",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {

        memberService.deleteMember(id);
    }
}