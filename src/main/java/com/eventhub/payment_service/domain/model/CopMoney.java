package com.eventhub.payment_service.domain.model;

import java.math.BigDecimal;

/** Stripe cobra el peso colombiano en centavos: 85.000 pesos se envían como 8.500.000. */
public final class CopMoney {

    private static final BigDecimal CENTAVOS_PER_PESO = BigDecimal.valueOf(100);

    private CopMoney() {
    }

    public static long toMinorUnits(BigDecimal pesos) {
        return pesos.multiply(CENTAVOS_PER_PESO).longValueExact();
    }

    public static BigDecimal toPesos(long minorUnits) {
        return BigDecimal.valueOf(minorUnits).movePointLeft(2);
    }
}
