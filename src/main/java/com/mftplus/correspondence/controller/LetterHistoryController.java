package com.mftplus.correspondence.controller;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.dto.request.LetterHistoryRequest;
import com.mftplus.correspondence.dto.response.LetterHistoryResponse;
import com.mftplus.correspondence.service.LetterHistoryService;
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
        path = "/api/v1/letterhistory",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class LetterHistoryController {
    private final LetterHistoryService letterHistoryService;

    public LetterHistoryController(LetterHistoryService letterHistoryService) {
        this.letterHistoryService = letterHistoryService;
    }

    //    POST

    @PostMapping
    public ResponseEntity<LetterHistoryResponse> create(
            @Valid LetterHistoryRequest request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterHistoryService.create(request));
    }

    //    POST ALL

    @PostMapping("/all")
    public ResponseEntity<List<LetterHistoryResponse>> createAll(
            @Valid List<LetterHistoryRequest> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterHistoryService.createAll(requests));
    }

    //    PUT

    @PutMapping("/edit/{id}")
    public ResponseEntity<Optional<LetterHistoryResponse>> update(
            @PathVariable UUID id,
            @Valid LetterHistoryRequest request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterHistoryService.update(id, request));
    }

    //    PUT ALL

    @PutMapping("/edit/all")
    public ResponseEntity<List<LetterHistoryResponse>> updateALL(
            List<UUID> ids,
            @Valid List<LetterHistoryRequest> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterHistoryService.updateALL(ids, requests));
    }

    //    DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        letterHistoryService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //    DELETE ALL

    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllById(List<UUID> ids){
        letterHistoryService.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    //    GET BY ID

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LetterHistoryResponse>> findById(@PathVariable UUID id){
        return ResponseEntity.ok(letterHistoryService.findById(id));
    }

    //    GET ALL

    @GetMapping("/all")
    public ResponseEntity<List<LetterHistoryResponse>> findAll(){
        return ResponseEntity.ok(letterHistoryService.findAll());
    }

    //    GET ALL PAGE

    @GetMapping
    public ResponseEntity<PageResponse<LetterHistoryResponse>> findAll(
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
                letterHistoryService.findAll(page, size)
        );
    }
}
