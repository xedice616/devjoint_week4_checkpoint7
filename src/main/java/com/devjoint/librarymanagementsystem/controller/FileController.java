package com.devjoint.librarymanagementsystem.controller;

import com.devjoint.librarymanagementsystem.service.FileStorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
@Tag(
        name = "Files",
        description = "Endpoints for uploading and downloading files"
)
public class FileController {

    private final FileStorageService fileStorageService;

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    @Operation(
            summary = "Upload a file",
            description = "Uploads a file to the server and returns the generated file name."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "File uploaded successfully"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "File upload failed"
            )
    })
    public ResponseEntity<String> uploadFile(

            @Parameter(
                    description = "File to upload",
                    required = true
            )
            @RequestParam("file") MultipartFile file) {

        try {

            String fileName =
                    fileStorageService.uploadFile(file);

            return ResponseEntity.ok(
                    "File uploaded successfully: " + fileName
            );

        } catch (IOException e) {

            return ResponseEntity.internalServerError()
                    .body("File upload failed.");
        }
    }

    @GetMapping("/download/{fileName}")
    @Operation(
            summary = "Download a file",
            description = "Downloads a file from the server using its file name."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "File downloaded successfully",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE,
                            schema = @Schema(
                                    type = "string",
                                    format = "binary"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "File not found"
            )
    })
    public ResponseEntity<ByteArrayResource> downloadFile(

            @Parameter(
                    description = "Name of the file to download",
                    example = "book-cover.jpg",
                    required = true
            )
            @PathVariable String fileName) {

        try {

            byte[] data =
                    fileStorageService.downloadFile(fileName);

            ByteArrayResource resource =
                    new ByteArrayResource(data);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + fileName + "\""
                    )
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(data.length)
                    .body(resource);

        } catch (IOException e) {

            return ResponseEntity.notFound().build();
        }
    }
}