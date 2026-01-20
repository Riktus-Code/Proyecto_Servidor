package org.iesvdm.proyecto_servidor.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(length = 120)
    private String name;
    @Column(length = 120)
    private String description;
    @Column(length = 120)
    private String imageUrl;
    @Column(length = 120)
    private String sku;

    @Column (nullable = false, precision = 10, scale = 3)
    private BigDecimal price;

    @Column
    private BigDecimal cuantity;

    @OneToMany (mappedBy = "product")
    @Builder.Default
    @ToString.Exclude
    @JsonIgnore
    private Set<CartItem> cartItems = new HashSet<>();

    @ManyToOne
    private Category category;



}
