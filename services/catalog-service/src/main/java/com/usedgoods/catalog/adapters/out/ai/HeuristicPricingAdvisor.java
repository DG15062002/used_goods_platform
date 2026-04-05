package com.usedgoods.catalog.adapters.out.ai;

import com.usedgoods.catalog.domain.Category;
import com.usedgoods.catalog.ports.PricingAdvisor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class HeuristicPricingAdvisor implements PricingAdvisor {

    @Override
    public BigDecimal suggestPrice(Category category, Map<String, String> attributes) {
        // Fallback-safe baseline pricing until an external AI model is integrated.
        return switch (category) {
            case PHONE -> new BigDecimal("220.00");
            case LAPTOP -> new BigDecimal("450.00");
            case FURNITURE -> new BigDecimal("180.00");
        };
    }
}
