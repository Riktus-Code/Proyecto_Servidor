package org.iesvdm.proyecto_servidor.Controller;

import lombok.extern.slf4j.Slf4j;
import org.iesvdm.proyecto_servidor.DTO.CartDTO;
import org.iesvdm.proyecto_servidor.Domain.CartItem;
import org.iesvdm.proyecto_servidor.Repository.ProductRepository;
import org.iesvdm.proyecto_servidor.Service.CartItemService;
import org.iesvdm.proyecto_servidor.Service.ProductService;
import org.iesvdm.proyecto_servidor.Domain.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CartItemService cartItemService;

    @GetMapping({"","/"})
    public List<Product> listAll() {
        log.info("List all products");
        return productService.findAll();
    }

    @PostMapping({"","/"})
    public Product createProduct(@RequestBody Product product) {
        log.info("Create product: "+product);
        return productService.save(product);
    }

    @GetMapping("/{id}")
    public Product findProduct(@PathVariable Long id) {
        log.info("Find product by id: "+id);
        return productService.findById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        log.info("Update product by id = "+id +" product: "+product);
        return productService.replace(id,product);
    }
    @PostMapping("/cart")
        public CartDTO createCartItem(@RequestParam Long userId) {
        log.info("Create carrito");
        return cartItemService.createCart(userId);
    }

    @GetMapping("/cart/{userId}")
    public CartDTO findCartItem(@PathVariable Long userId) {
        log.info("Find cart");
        return cartItemService.getCartByUser(userId);

    }

    @PostMapping("/cart/add")
    public CartDTO addCartItem(@RequestParam Long userId,
                               @RequestParam Long productId,
                               @RequestParam(defaultValue = "1") BigDecimal quantity) {
        return cartItemService.addToCart(userId, productId, quantity);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        log.info("Delete product by id: "+id);
        this.productService.delete(id);
    }


}
