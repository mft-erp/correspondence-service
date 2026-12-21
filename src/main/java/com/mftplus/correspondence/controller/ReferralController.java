package com.mftplus.correspondence.controller;


import com.mftplus.correspondence.dto.PageResponse;
import com.mftplus.correspondence.model.Referral;
import com.mftplus.correspondence.service.ReferralService;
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
        path = "/api/v1/referral",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public class ReferralController {

    private final ReferralService referralService;

    public ReferralController(ReferralService referralService) {
        this.referralService = referralService;
    }

    //    POST

    @PostMapping
    public ResponseEntity<Referral> create(
            @Valid Referral request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(referralService.create(request));
    }

    //    POST ALL

    @PostMapping("/all")
    public ResponseEntity<List<Referral>> createAll(
            @Valid List<Referral> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(referralService.createAll(requests));
    }

    //    PUT

    @PutMapping("/edit/{id}")
    public ResponseEntity<Optional<Referral>> update(
            @PathVariable UUID id,
            @Valid Referral request,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(referralService.update(id, request));
    }

    //    PUT ALL

    @PutMapping("/edit/all")
    public ResponseEntity<List<Referral>> updateALL(
            List<UUID> ids,
            @Valid List<Referral> requests,
            BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) throw new RuntimeException();
        return ResponseEntity.ok(referralService.updateALL(ids, requests));
    }

    //    DELETE

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        referralService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    //    DELETE ALL

    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllById(List<UUID> ids){
        referralService.deleteAllById(ids);
        return ResponseEntity.noContent().build();
    }

    //    GET BY ID

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Referral>> findById(@PathVariable UUID id){
        return ResponseEntity.ok(referralService.findById(id));
    }

    //    GET ALL

    @GetMapping("/all")
    public ResponseEntity<List<Referral>> findAll(){
        return ResponseEntity.ok(referralService.findAll());
    }

//    GET ALL PAGE

    @GetMapping
    public ResponseEntity<PageResponse<Referral>> findAll(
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
                referralService.findAll(page, size)
        );
    }
}
