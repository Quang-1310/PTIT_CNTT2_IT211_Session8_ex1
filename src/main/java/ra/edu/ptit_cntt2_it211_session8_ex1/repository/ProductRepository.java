package ra.edu.ptit_cntt2_it211_session8_ex1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session8_ex1.model.entity.Product;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :qty WHERE p.sku = :sku")
    int stockInUpdate(@Param("sku") String sku, @Param("qty") Integer qty);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku AND p.quantity >= :qty")
    int stockOutUpdate(@Param("sku") String sku, @Param("qty") Integer qty);
}
