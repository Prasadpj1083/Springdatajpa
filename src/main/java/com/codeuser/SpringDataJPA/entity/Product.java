package com.codeuser.SpringDataJPA.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.text.DecimalFormat;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(catalog = "springjpa")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private int id;

    @Column(nullable = false, length = 20)
     private String sku;
     private String title;
     private DecimalFormat price;
     private LocalDateTime createdAt;
     private LocalDateTime updatedAt;

}
