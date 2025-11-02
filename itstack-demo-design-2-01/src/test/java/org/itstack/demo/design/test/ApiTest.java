package org.itstack.demo.design.test;

import org.itstack.demo.design.CacheService;
import org.itstack.demo.design.cuisine.impl.CacheServiceImpl;
import org.junit.Test;

public class ApiTest {

    @Test
    public void test_CacheService() {

        CacheService cacheService = new CacheServiceImpl();

        // 测试EGM策略
        cacheService.set("user_name_01", "小傅哥", 1);
        String val01 = cacheService.get("user_name_01", 1);
        System.out.println("EGM测试结果：" + val01);

        // 测试IIR策略
        cacheService.set("user_name_02", "小傅哥", 2);
        String val02 = cacheService.get("user_name_02", 2);
        System.out.println("IIR测试结果：" + val02);

        // 测试RedisUtils策略
        cacheService.set("user_name_03", "小傅哥", 3);
        String val03 = cacheService.get("user_name_03", 3);
        System.out.println("RedisUtils测试结果：" + val03);

        // 测试RedisCluster策略
        cacheService.set("user_name_04", "小傅哥", 4);
        String val04 = cacheService.get("user_name_04", 4);
        System.out.println("RedisCluster测试结果：" + val04);

    }

}
