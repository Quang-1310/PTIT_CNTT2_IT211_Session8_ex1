package ra.edu.ptit_cntt2_it211_session8_ex1.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import ra.edu.ptit_cntt2_it211_session8_ex1.model.entity.InventoryLog;
import ra.edu.ptit_cntt2_it211_session8_ex1.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session8_ex1.repository.InventoryLogRepository;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ProductAspect {
    private final InventoryLogRepository inventoryLogRepository;

    @Before(value = "execution(* ra.edu.ptit_cntt2_it211_session8_ex1.service.ProductService.deleteProduct(..)) && args(productId, role)", argNames = "productId,role")
    public void checkSecurity(Long productId, String role) {
        if ("STAFF".equalsIgnoreCase(role)) {
            throw new SecurityException("Bạn không có quyền xoá sản phẩm! Quyền hạn yêu cầu: ADMIN");
        }
    }

    @AfterReturning(value = "execution(* ra.edu.ptit_cntt2_it211_session8_ex1.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockIn(String sku, Integer quantity, String username, String role) {
        String logDetail = "[" + LocalDateTime.now() + "] - User: " + username + " performed STOCK_IN successfully. Quantity changed: " + quantity + " for SKU: " + sku;

        System.out.println(logDetail);

        InventoryLog inventoryLog = InventoryLog.builder()
                .timeStamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail(logDetail)
                .build();
        inventoryLogRepository.save(inventoryLog);
    }

    @AfterReturning(value = "execution(* ra.edu.ptit_cntt2_it211_session8_ex1.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockOut(String sku, Integer quantity, String username, String role) {
        String logDetail = "[" + LocalDateTime.now() + "] - User: " + username + " performed STOCK_OUT successfully. Quantity changed: " + quantity + " for SKU: " + sku;

        System.out.println(logDetail);

        InventoryLog inventoryLog = InventoryLog.builder()
                .timeStamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail(logDetail)
                .build();
        inventoryLogRepository.save(inventoryLog);
    }

    @Around("execution(* ra.edu.ptit_cntt2_it211_session8_ex1.service.ProductService.inspectInventory(..))")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        System.out.println("====== [PERFORMANCE LOG] ======");
        System.out.println("Hàm " + joinPoint.getSignature().getName() + " thực thi trong: " + executionTime + " ms");
        System.out.println("===============================");

        return result;
    }
}
