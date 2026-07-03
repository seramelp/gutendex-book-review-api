package com.morotech.bookreview.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    /**
     * Configures Swagger/OpenAPI metadata.
     */
    @Bean
    public OpenAPI bookReviewOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Book Review API")
                        .version("1.0.0")
                        .description("REST API for searching books and managing book reviews."));
    }
}
