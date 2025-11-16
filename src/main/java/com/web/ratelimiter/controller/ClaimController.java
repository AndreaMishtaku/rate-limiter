package com.web.ratelimiter.controller;

import com.web.ratelimiter.exception.CustomException;
import com.web.ratelimiter.model.ui.ClaimDto;
import com.web.ratelimiter.service.ClaimService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/claims")
public class ClaimController {
    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @GetMapping("/{id}")
    public ClaimDto getClaim(@PathVariable Long id) throws CustomException {
        return claimService.getClaim(id);
    }

    @PostMapping
    public ResponseEntity<ClaimDto> createClaim(@Validated @RequestBody ClaimDto claimDto) {
        claimDto = claimService.createClaim(claimDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(claimDto.getClaimId())
                .toUri();
        return ResponseEntity.created(location)
                .build();
    }
}
