
package com.event_pass.ordenes;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:ordenes_test;MODE=MySQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
		"app.jwt.secret-base64=RXZlbnRQYXNzT3JkZW5lc1Rlc3RTZWNyZXRLZXkyMDI2IQ==",
		"app.jwt.issuer=eventpass-users"
})
class OrdenesApplicationTests {

    @Test
    void contextLoads() {
    }

}
