package org.iesvdm.proyecto_servidor.Domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(length = 120)
    private String name;
    @Column(length = 120)
    private String description;

    @OneToMany (mappedBy = "category")
    @Builder.Default
    @ToString.Exclude
    private Set<Product> products = new HashSet<>();

}
