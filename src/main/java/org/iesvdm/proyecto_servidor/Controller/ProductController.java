package org.iesvdm.proyecto_servidor.Controller;

import lombok.extern.slf4j.Slf4j;
import org.iesvdm.proyecto_servidor.Repository.ProductRepository;
import org.iesvdm.proyecto_servidor.Service.ProductService;
import org.iesvdm.proyecto_servidor.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/v1/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;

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

    @ResponseBody
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        log.info("Delete product by id: "+id);
        this.productService.delete(id);
    }


}
