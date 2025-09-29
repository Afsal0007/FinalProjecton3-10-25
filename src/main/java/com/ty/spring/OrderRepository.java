package com.ty.spring;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // you can add custom query methods later if needed, for example:
    // List<Order> findByUserId(Long userId);
    // List<Order> findByStatus(String status);
}
