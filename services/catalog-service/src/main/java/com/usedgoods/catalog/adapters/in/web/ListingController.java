package com.usedgoods.catalog.adapters.in.web;

import com.usedgoods.catalog.application.CreateListingUseCase;
import com.usedgoods.catalog.domain.Category;
import com.usedgoods.catalog.domain.Listing;
import com.usedgoods.catalog.ports.ListingRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/listings")
@Validated
public class ListingController {

    private final CreateListingUseCase createListingUseCase;
    private final ListingRepository listingRepository;

    public ListingController(CreateListingUseCase createListingUseCase, ListingRepository listingRepository) {
        this.createListingUseCase = createListingUseCase;
        this.listingRepository = listingRepository;
    }

    @PostMapping
    public Listing create(@RequestBody @Validated CreateListingRequest request) {
        return createListingUseCase.create(
                request.sellerId(),
                request.category(),
                request.title(),
                request.description(),
                request.price(),
                request.attributes()
        );
    }

    @GetMapping
    public List<Listing> search(@RequestParam(required = false) Category category,
                                @RequestParam(required = false) BigDecimal minPrice,
                                @RequestParam(required = false) BigDecimal maxPrice) {
        return listingRepository.search(category, minPrice, maxPrice);
    }

    public record CreateListingRequest(
            @NotNull UUID sellerId,
            @NotNull Category category,
            @NotBlank String title,
            @NotBlank String description,
            BigDecimal price,
            @NotNull Map<String, String> attributes
    ) {
    }
}
