package org.iesvdm.proyecto_servidor.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(length = 120)
    private String email;
    @Column(length = 120)
    private String username;
    @Column(length = 120)
    private String confirmPassword;

    @Column
    private LocalDate birthDate;

    @OneToMany(mappedBy = "user")
    @Builder.Default
    @ToString.Exclude
    @JsonIgnore
    private Set<CartItem> carItems = new HashSet<>();




}
