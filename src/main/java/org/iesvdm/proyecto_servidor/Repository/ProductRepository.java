package org.iesvdm.proyecto_servidor.Repository;

import org.iesvdm.proyecto_servidor.Domain.Category;
import org.iesvdm.proyecto_servidor.Domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    public List<Product> findByCategory(Category category);
}
