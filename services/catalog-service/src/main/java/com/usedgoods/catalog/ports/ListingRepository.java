package com.usedgoods.catalog.ports;

import com.usedgoods.catalog.domain.Category;
import com.usedgoods.catalog.domain.Listing;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ListingRepository {
    Listing save(Listing listing);
    Optional<Listing> findById(UUID id);
    List<Listing> search(Category category, BigDecimal minPrice, BigDecimal maxPrice);
}
