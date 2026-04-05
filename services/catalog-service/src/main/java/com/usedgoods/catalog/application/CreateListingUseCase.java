package com.usedgoods.catalog.application;

import com.usedgoods.catalog.domain.Category;
import com.usedgoods.catalog.domain.Listing;
import com.usedgoods.catalog.ports.ListingRepository;
import com.usedgoods.catalog.ports.PricingAdvisor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Service
public class CreateListingUseCase {

    private final ListingRepository listingRepository;
    private final PricingAdvisor pricingAdvisor;

    public CreateListingUseCase(ListingRepository listingRepository, PricingAdvisor pricingAdvisor) {
        this.listingRepository = listingRepository;
        this.pricingAdvisor = pricingAdvisor;
    }

    public Listing create(UUID sellerId,
                          Category category,
                          String title,
                          String description,
                          BigDecimal price,
                          Map<String, String> attributes) {
        BigDecimal effectivePrice = price;
        if (effectivePrice == null) {
            effectivePrice = pricingAdvisor.suggestPrice(category, attributes);
        }
        Listing listing = new Listing(sellerId, category, title, description, effectivePrice, attributes);
        return listingRepository.save(listing);
    }
}
