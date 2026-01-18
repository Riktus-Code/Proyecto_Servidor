package org.iesvdm.proyecto_servidor.Repository;

import org.iesvdm.proyecto_servidor.Domain.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarItemRepository extends JpaRepository<CartItem, Long> {
    @Modifying(clearAutomatically = true)
    @Query(value = "DELETE FROM cart_item WHERE product_id = :productId", nativeQuery = true)
    void deleteByProductId(@Param("productId") Long productId);
    //creamos la query para buscar el carro por idUser e idProduct
    @Modifying(clearAutomatically = true)
    @Query(value = "SELECT * FROM cart_item WHERE user_id = :userId AND product_id = :productId", nativeQuery = true)
    CartItem findByUserIdAndProductId(@Param("userId") Long userId, @Param("productId") Long productId);

    @Modifying
    @Query(value = "SELECT * FROM cart_item WHERE user_id = :userId", nativeQuery = true)
    List<CartItem> findByUserId(@Param("userId") Long userId);

}


