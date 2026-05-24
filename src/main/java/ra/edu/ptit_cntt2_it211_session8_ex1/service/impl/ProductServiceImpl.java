package ra.edu.ptit_cntt2_it211_session8_ex1.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session8_ex1.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session8_ex1.repository.ProductRepository;
import ra.edu.ptit_cntt2_it211_session8_ex1.service.ProductService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Transactional
    public void stockIn(String sku, Integer quantity, String username, String role) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại với SKU: " + sku));
        productRepository.stockInUpdate(sku, quantity);
    }

    @Transactional
    public void stockOut(String sku, Integer quantity, String username, String role) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại với SKU: " + sku));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Lỗi: Số lượng xuất kho vượt quá số lượng hiện có!");
        }
        productRepository.stockOutUpdate(sku, quantity);
    }

    @Override
    public void deleteProduct(Long productId, String role) {
        productRepository.findById(productId).orElseThrow(() -> new NoSuchElementException("Không tìm thấy sản phẩm"));
        productRepository.deleteById(productId);
    }

    @Override
    public Map<String, Object> inspectInventory() {
        try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        List<Product> products = productRepository.findAll();
        int totalQuantity = products.stream().mapToInt(Product::getQuantity).sum();
        double totalValue = products.stream().mapToDouble(p -> p.getQuantity() * p.getPrice()).sum();

        Map<String, Object> report = new HashMap<>();
        report.put("totalProductsType", products.size());
        report.put("totalQuantity", totalQuantity);
        report.put("totalValue", totalValue);
        return report;
    }
}
