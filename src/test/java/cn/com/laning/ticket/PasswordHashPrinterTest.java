package cn.com.laning.ticket;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 临时工具类：生成 BCrypt 哈希，用于往数据库里塞测试用户的密码。
 * 注意：不加 @SpringBootTest，不需要启动容器，毫秒级跑完。
 * 用途完成后可删除，或保留到阶段 2 结束用来批量造账号。
 */
class PasswordHashPrinterTest {

    @Test
    void printHash() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("123456");

        System.out.println("========== 复制下面这一行 ==========");
        System.out.println(hash);
        System.out.println("========== 自检(应为 true) ==========");
        System.out.println(encoder.matches("123456", hash));
    }
}
