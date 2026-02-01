package net.si.obituaryalimtalk.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Obituary Alimtalk API")
                        .description("부고장 알림톡 서비스 API 문서")
                        .version("v1.0.0"));
    }
}

