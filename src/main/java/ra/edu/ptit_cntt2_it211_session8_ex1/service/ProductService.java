package ra.edu.ptit_cntt2_it211_session8_ex1.service;

import ra.edu.ptit_cntt2_it211_session8_ex1.model.entity.Product;

import java.util.List;
import java.util.Map;

public interface ProductService {
    List<Product> getProducts();
    void stockIn(String sku, Integer quantity, String username, String role);
    void stockOut(String sku, Integer quantity, String username, String role);
    void deleteProduct(Long productId, String role);
    Map<String, Object> inspectInventory();
}
