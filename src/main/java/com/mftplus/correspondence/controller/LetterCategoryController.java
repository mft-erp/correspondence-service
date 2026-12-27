package com.mftplus.correspondence.controller;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterCategoryRequest;
import com.mftplus.correspondence.dto.response.LetterCategoryResponse;
import com.mftplus.correspondence.service.LetterCategoryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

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

    //    POST

    @PostMapping
    public ResponseEntity<LetterCategoryResponse> create(
            @Valid LetterCategoryRequest request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterCategoryService.create(request));
    }

    //    POST ALL

    @PostMapping("/all")
    public ResponseEntity<List<LetterCategoryResponse>> createAll(
            @Valid List<LetterCategoryRequest> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterCategoryService.createAll(requests));
    }

    //    PUT

    @PutMapping("/edit/{id}")
    public ResponseEntity<Optional<LetterCategoryResponse>> update(
            @PathVariable UUID id,
            @Valid LetterCategoryRequest request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterCategoryService.update(id, request));
    }

    //    PUT ALL

    @PutMapping("/edit/all")
    public ResponseEntity<List<LetterCategoryResponse>> updateALL(
            List<UUID> ids,
            @Valid List<LetterCategoryRequest> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterCategoryService.updateALL(ids, requests));
    }

    //    DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        letterCategoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //    DELETE ALL

    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllById(List<UUID> ids){
        letterCategoryService.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    //    GET BY ID

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LetterCategoryResponse>> findById(@PathVariable UUID id){
        return ResponseEntity.ok(letterCategoryService.findById(id));
    }

    //    GET ALL

    @GetMapping("/all")
    public ResponseEntity<List<LetterCategoryResponse>> findAll(){
        return ResponseEntity.ok(letterCategoryService.findAll());
    }

    //    GET ALL PAGE

    @GetMapping
    public ResponseEntity<PageResponse<LetterCategoryResponse>> findAll(
//            @Parameter(description = "Page number, starts from zero")
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

//            @Parameter(description = "Number of users per page")
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Minimum size is 1")
            @Max(value = 100, message = "Maximum size is 100")
            int size

////            @Parameter(description = "Filter by active status")
//            @RequestParam(required = false)
//            Boolean active
    ){
        return ResponseEntity.ok(
                letterCategoryService.findAll(page, size)
        );
    }
}
