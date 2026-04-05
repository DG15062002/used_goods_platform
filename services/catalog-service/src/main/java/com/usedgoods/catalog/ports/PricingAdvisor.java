package com.usedgoods.catalog.ports;

import com.usedgoods.catalog.domain.Category;

import java.math.BigDecimal;
import java.util.Map;

public interface PricingAdvisor {
    BigDecimal suggestPrice(Category category, Map<String, String> attributes);
}
