package com.pluralsight;

import java.math.BigDecimal;

public class Cash extends Asset {

    public Cash(String description, String dateAcquired, BigDecimal originalCost) {
        super(description, dateAcquired, originalCost);
    }

    // Cash value does not change
    @Override
    public BigDecimal getValue() {
        return getOriginalCost();
    }

    // Issue: Cash must implement the abstract getValue() method.

    // Option 1: Override getValue() and return the original cost.

    // Option 2: Make Cash abstract, but then we cannot create
    // a Cash object directly.

    // I chose option 1 because the value of cash does not change.
}