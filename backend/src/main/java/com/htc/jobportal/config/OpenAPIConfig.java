package com.htc.jobportal.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(
        info = @Info(title = "JobPortal API", version = "v1",contact = @Contact(
        		name="HTC Global Sevices",email="contact@htcinc.com",url="www.htcinc.com")),
        servers = {
        		@Server(description = "Local ENV",url = "http://localhost:8093"),
        		@Server(description = "Test ENV",url = "http://localhost:8093"),
        		@Server(description = "Prod ENV",url = "http://localhost:8093"),
        },
        security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer"
)
public class OpenAPIConfig {

}
