package com.claude.aiagent.util;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Product {
    @Id
    Long id;
    String name;
    BigDecimal price;
}
