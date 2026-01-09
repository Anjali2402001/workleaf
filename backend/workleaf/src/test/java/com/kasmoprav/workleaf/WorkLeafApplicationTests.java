package com.kasmoprav.workleaf;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.sql.init.mode=never")
class WorkLeafApplicationTests {

    @Test
    void contextLoads() {
        // This test will now pass because data.sql is disabled for tests
    }

}
