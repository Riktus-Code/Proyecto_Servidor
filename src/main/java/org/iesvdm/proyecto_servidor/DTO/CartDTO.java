package org.iesvdm.proyecto_servidor.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesvdm.proyecto_servidor.Domain.CartItem;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartDTO {
    public List<CartItem> cartItems;
    public BigDecimal total;
}
