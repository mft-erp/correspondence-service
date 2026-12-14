package com.mftplus.correspondence.controller;

import com.mftplus.correspondence.model.LetterCategory;
import com.mftplus.correspondence.service.LetterCategoryService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.hibernate.annotations.Parameter;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        path = "/api/v1/letterCategory",
        produces = MediaType.APPLICATION_JSON_VALUE
)

public class LetterCategoryController {
    private final LetterCategoryService letterCategoryService;

    public LetterCategoryController(LetterCategoryService letterCategoryService) {
        this.letterCategoryService = letterCategoryService;
    }

    @GetMapping
    public ResponseEntity<PageResponse<LetterCategory>> findAll(
            @Parameter(description = "Page number, starts from zero")
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

            @Parameter(description = "Number of users per page")
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Minimum size is 1")
            @Max(value = 100, message = "Maximum size is 100")
            int size,

            @Parameter(description = "Filter by active status")
            @RequestParam(required = false)
            Boolean active
    ){
        return ResponseEntity.ok(
                letterCategoryService.findAll()
        );
    }
}
