package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@FunctionalInterface
public interface Promotie {
    BigDecimal aplica(Comanda comanda, LocalDateTime acum);
}
