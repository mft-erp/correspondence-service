package com.mftplus.correspondence.controller;

import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Attachment;
import com.mftplus.correspondence.service.AttachmentService;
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
        path = "/api/v1/Attachment",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class AttachmentController {
    private final AttachmentService attachmentService;

    public AttachmentController(AttachmentService attachmentService) {
        this.attachmentService = attachmentService;
    }

//    POST

    @PostMapping
    public ResponseEntity<Attachment> create(
            @Valid Attachment request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(attachmentService.create(request));
    }

//    POST ALL

    @PostMapping("/all")
    public ResponseEntity<List<Attachment>> createAll(
            @Valid List<Attachment> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(attachmentService.createAll(requests));
    }

//    PUT

    @PutMapping("/edit/{id}")
    public ResponseEntity<Optional<Attachment>> update(
            @PathVariable UUID id,
            @Valid Attachment request,
            BindingResult bindingResult
            )
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(attachmentService.update(id, request));
    }

//    PUT ALL

    @PutMapping("/edit/all")
    public ResponseEntity<List<Attachment>> updateAll(
            List<UUID> uuids,
            @Valid List<Attachment> requests,
            BindingResult bindingResult)
        {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(attachmentService.updateALL(uuids, requests));
        }

//     DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(
            @PathVariable UUID id){
                attachmentService.deleteById(id);
                return ResponseEntity.noContent().build();
    }

//    DELETE ALL

    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllById(List<UUID> ids){
                attachmentService.deleteAllById(ids);
                return ResponseEntity.noContent().build();
    }

//    GET BY ID

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Attachment>> findById(
            @PathVariable UUID id)
    {
        return ResponseEntity.ok(attachmentService.findById(id));
    }
//    GET ALL

    @GetMapping("/all")
    public ResponseEntity<List<Attachment>> findAll()
    {
        return ResponseEntity.ok(attachmentService.findAll());
    }

//    GET ALL PAGE

    @GetMapping
    public ResponseEntity<PageResponse<Attachment>> findAll(
//            @Parameter(description = "Page number, starts from zero")
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "Page must be zero or greater")
            int page,

//            @Parameter(description = "Number of users per page")
            @RequestParam(defaultValue = "10")
            @Min(value = 1, message = "Minimum size is 1")
            @Max(value = 100, message = "Maximum size is 100")
            int size

//            @Parameter(description = "Filter by active status")
//            @RequestParam(required = false)
//            Boolean active
    ){
        return ResponseEntity.ok(
                attachmentService.findAll(page, size)
        );
    }
}
