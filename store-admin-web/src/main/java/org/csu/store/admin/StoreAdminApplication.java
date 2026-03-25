package org.csu.store.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 商城后台管理系统启动类
 */
@SpringBootApplication(scanBasePackages = {"org.csu.store"})
public class StoreAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(StoreAdminApplication.class, args);
        System.out.println("====================================");
        System.out.println("商城后台管理系统启动成功！");
        System.out.println("====================================");
    }
}
