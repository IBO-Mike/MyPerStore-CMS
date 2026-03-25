package org.csu.store.model.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 实体类测试
 */
class EntityTest {

    @Test
    void testUserEntity() {
        User user = new User();
        user.setUsername("admin");
        user.setNickname("管理员");
        assertNotNull(user.getUsername());
        assertEquals("admin", user.getUsername());
    }

    @Test
    void testProductEntity() {
        Product product = new Product();
        product.setName("测试商品");
        product.setPrice(new java.math.BigDecimal("99.00"));
        assertNotNull(product.getName());
        assertNotNull(product.getPrice());
    }

    @Test
    void testOrderEntity() {
        Order order = new Order();
        order.setOrderNo("ORD202501010001");
        order.setStatus(1);
        assertNotNull(order.getOrderNo());
        assertEquals(1, order.getStatus());
    }
}
