package com.mftplus.correspondence.controller;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.LetterRecipient;
import com.mftplus.correspondence.service.LetterRecipientService;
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
        path = "/api/v1/letterrecipient",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class LetterRecipientController {
    private final LetterRecipientService letterRecipientService;

    public LetterRecipientController(LetterRecipientService letterRecipientService) {
        this.letterRecipientService = letterRecipientService;
    }

    //    POST

    @PostMapping
    public ResponseEntity<LetterRecipient> create(
            @Valid LetterRecipient request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterRecipientService.create(request));
    }

    //    POST ALL

    @PostMapping("/all")
    public ResponseEntity<List<LetterRecipient>> createAll(
            @Valid List<LetterRecipient> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterRecipientService.createAll(requests));
    }

    //    PUT

    @PutMapping("/edit/{id}")
    public ResponseEntity<Optional<LetterRecipient>> update(
            @PathVariable UUID id,
            @Valid LetterRecipient request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterRecipientService.update(id, request));
    }

    //    PUT ALL

    @PutMapping("/edit/all")
    public ResponseEntity<List<LetterRecipient>> updateALL(
            List<UUID> ids,
            @Valid List<LetterRecipient> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(letterRecipientService.updateALL(ids, requests));
    }

    //    DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        letterRecipientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //    DELETE ALL

    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllById(List<UUID> ids){
        letterRecipientService.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    //    GET BY ID

    @GetMapping("/{id}")
    public ResponseEntity<Optional<LetterRecipient>> findById(@PathVariable UUID id){
        return ResponseEntity.ok(letterRecipientService.findById(id));
    }

    //    GET ALL

    @GetMapping("/all")
    public ResponseEntity<List<LetterRecipient>> findAll(){
        return ResponseEntity.ok(letterRecipientService.findAll());
    }

    //    GET ALL PAGE

    @GetMapping
    public ResponseEntity<PageResponse<LetterRecipient>> findAll(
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
                letterRecipientService.findAll(page, size)
        );
    }
}
