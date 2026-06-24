package university_management_system.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI universityApi() {

        return new OpenAPI()
                .info(new Info()
                        .title("University Management System API")
                        .version("1.0")
                        .description("Final Spring Boot Project"));
    }
}