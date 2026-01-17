package org.iesvdm.proyecto_servidor.Repository;

import org.iesvdm.proyecto_servidor.domain.CartItem;
import org.iesvdm.proyecto_servidor.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CarItemRepository extends JpaRepository<CartItem, Long> {
    @Modifying(clearAutomatically = true)
    @Query(value = "DELETE FROM cart_item WHERE product_id = :productId", nativeQuery = true)
    void deleteByProductId(@Param("productId") Long productId);
}
