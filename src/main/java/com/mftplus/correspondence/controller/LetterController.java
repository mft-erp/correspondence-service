package com.mftplus.correspondence.controller;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Letter;
import com.mftplus.correspondence.model.LetterCategory;
import com.mftplus.correspondence.service.LetterService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(
        path =  "/api/v1/letters",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class LetterController {

    private final LetterService letterService;

    public LetterController(LetterService letterService) {
        this.letterService = letterService;
    }

//    POST

    @PostMapping
    public ResponseEntity<Letter> create(
            @Valid Letter request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors())  throw new RuntimeException();
        return ResponseEntity.ok(letterService.create(request));
    }

//    POST ALL

    @PostMapping("all")
    public ResponseEntity<List<Letter>> createAll(
            @Valid @RequestBody List<Letter> request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors())  throw new RuntimeException();
        return ResponseEntity.ok(letterService.createAll(request));
    }

//    PUT

    @PutMapping("edit/{id}")
    public ResponseEntity<Optional<Letter>> update(
            @PathVariable UUID id,
            @Valid Letter request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterService.update(id, request));
    }

//    PUT ALL

    @PutMapping("edit/all")
    public ResponseEntity<List<Letter>> updateAll(
            List<UUID> uuids,
            @Valid List<Letter> request,
            BindingResult bindingResult)
        {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterService.updateALL(uuids, request));
        }

//        DELETE

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deleteById(
            @PathVariable UUID id)
    {
        letterService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

//    DELETE ALL

    @DeleteMapping("/delete/all")
    public ResponseEntity<List<Letter>> deleteAllById(List<UUID> ids)
    {
        letterService.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

//    GET BY ID

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Letter>> findById(@PathVariable UUID id)
    {
        return ResponseEntity.ok(letterService.findById(id));
    }

//    GET ALL

    @GetMapping("/all")
    public ResponseEntity<List<Letter>> findAll()
    {
        return ResponseEntity.ok(letterService.findAll());
    }

//    GET ALL PAGE

    @GetMapping
    public ResponseEntity<PageResponse<Letter>> findAll(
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
        return ResponseEntity.ok(letterService.findAll(page, size));
    }
}
