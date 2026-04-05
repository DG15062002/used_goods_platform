package com.usedgoods.catalog.adapters.out.persistence;

import com.usedgoods.catalog.domain.Category;
import com.usedgoods.catalog.domain.Listing;
import com.usedgoods.catalog.ports.ListingRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryListingRepository implements ListingRepository {

    private final ConcurrentHashMap<UUID, Listing> data = new ConcurrentHashMap<>();

    @Override
    public Listing save(Listing listing) {
        data.put(listing.getId(), listing);
        return listing;
    }

    @Override
    public Optional<Listing> findById(UUID id) {
        return Optional.ofNullable(data.get(id));
    }

    @Override
    public List<Listing> search(Category category, BigDecimal minPrice, BigDecimal maxPrice) {
        List<Listing> result = new ArrayList<>();
        for (Listing listing : data.values()) {
            if (category != null && listing.getCategory() != category) {
                continue;
            }
            if (minPrice != null && listing.getPrice().compareTo(minPrice) < 0) {
                continue;
            }
            if (maxPrice != null && listing.getPrice().compareTo(maxPrice) > 0) {
                continue;
            }
            result.add(listing);
        }
        return result;
    }
}
