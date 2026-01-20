package org.iesvdm.proyecto_servidor.Service;

import jakarta.transaction.Transactional;
import org.iesvdm.proyecto_servidor.DTO.CartDTO;
import org.iesvdm.proyecto_servidor.Domain.CartItem;
import org.iesvdm.proyecto_servidor.Domain.Product;
import org.iesvdm.proyecto_servidor.Domain.User;
import org.iesvdm.proyecto_servidor.Repository.CarItemRepository;
import org.iesvdm.proyecto_servidor.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CartItemService {
    @Autowired
    private CarItemRepository carItemRepository;
    @Autowired
    private ProductRepository productRepository;

    public CartItem savetotal(CartItem cartItem) {
        return carItemRepository.save(cartItem);
    }

    public void delete(CartItem cartItem) {
        carItemRepository.delete(cartItem);
    }

    public List<CartItem> findAll() {
        return carItemRepository.findAll();
    }

    public CartItem findById(Long id) {
        return carItemRepository.findById(id).orElse(null);
    }
    @Transactional
    public CartDTO addToCart(Long userId,Long productId, BigDecimal quantity ) {
        CartItem cartItemExisting = carItemRepository.findByUserIdAndProductId(userId, productId);

        if (cartItemExisting == null) {
            cartItemExisting = new CartItem();
            cartItemExisting.setUser(User.builder().id(userId).build());
            cartItemExisting.setProduct(Product.builder().id(productId).build());
            cartItemExisting.setQuantity(quantity);
            cartItemExisting.setCreateDate(LocalDateTime.now());
        } else {
            cartItemExisting.setQuantity(cartItemExisting.getQuantity().add(quantity));
        }

        cartItemExisting.setModifiedDate(LocalDateTime.now());
        carItemRepository.save(cartItemExisting);

        return getCartByUser(userId);

    }

    public CartDTO getCartByUser(Long userId) {
        //devolvemos el carrito co  n el total
        List<CartItem> items = carItemRepository.findByUserId(userId);

        BigDecimal total = BigDecimal.ZERO;
        for (CartItem item : items) {
            Product product = productRepository.findById(item.getProduct().getId()).orElse(null);
            total = total.add(item.getQuantity().multiply(product.getPrice()));
        }

        return new CartDTO(items, total);
    }
    //creamos un carrito vacio asociado a un user
    public CartDTO createCart(Long userId) {
        return new CartDTO();
    }
}
