package ra.edu.ptit_cntt2_it211_session8_ex1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session8_ex1.model.dto.RequestDTO;
import ra.edu.ptit_cntt2_it211_session8_ex1.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session8_ex1.service.ProductService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getProducts());
    }

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody RequestDTO requestDTO) {

        productService.stockIn(requestDTO.getSku(), requestDTO.getQuantity(), username, role);
        return ResponseEntity.ok("Nhập kho thành công!");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody RequestDTO requestDTO) {

        productService.stockOut(requestDTO.getSku(), requestDTO.getQuantity(), username, role);
        return ResponseEntity.ok("Xuất kho thành công!");
    }

    @GetMapping("/inspect")
    public ResponseEntity<Map<String, Object>> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        Map<String, Object> report = productService.inspectInventory();
        return ResponseEntity.ok(report);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable("id") Long id) {

        productService.deleteProduct(id, role);
        return ResponseEntity.ok("Xóa sản phẩm thành công!");
    }
}
