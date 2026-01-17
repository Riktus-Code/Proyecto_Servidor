package org.iesvdm.proyecto_servidor.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.iesvdm.proyecto_servidor.Repository.CarItemRepository;
import org.iesvdm.proyecto_servidor.Repository.ProductRepository;
import org.iesvdm.proyecto_servidor.domain.Category;
import org.iesvdm.proyecto_servidor.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.color.ProfileDataException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CarItemRepository carItemRepository;
    @Autowired private EntityManager entityManager;

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public List<Product> findByCategory(Category category) {
        return productRepository.findByCategory(category);
    }
    @Transactional
    public void delete(Long id) {
        carItemRepository.deleteByProductId(id);
        productRepository.findById(id).ifPresent(productRepository::delete);

    }
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    @Transactional
    public Product replace(Long id, Product product) {
        return productRepository.findById(id)
                .map(existing -> {
                    // machacamos los datos anteriorres con los nuevos usando el existing
                    existing.setName(product.getName());
                    existing.setDescription(product.getDescription());
                    existing.setImageUrl(product.getImageUrl());
                    existing.setSku(product.getSku());
                    existing.setPrice(product.getPrice());
                    existing.setCuantity(product.getCuantity());
                    existing.setCategory(product.getCategory());
                    return productRepository.save(existing);
                })
                .orElseThrow(() -> new EntityNotFoundException("Producto " + id + " no encontrado"));
    }
}
