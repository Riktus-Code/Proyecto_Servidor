package org.iesvdm.proyecto_servidor.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column
    private BigDecimal quantity;
    @Column
    private LocalDateTime createDate;
    @Column
    private LocalDateTime modifiedDate;


    @ManyToOne
    private User user;

    @ManyToOne
    private Product product;

}
