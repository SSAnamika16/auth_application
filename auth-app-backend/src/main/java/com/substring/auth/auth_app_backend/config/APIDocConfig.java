package com.substring.auth.auth_app_backend.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Generic Auth Application." ,
                description = "Generic Auth App that can be used with any application.",
                contact = @Contact(
                        name = "Auth App",
                        url = "https://www.authapp.com",
                        email = "jhssanamika@gmail.com"
                ),

                version = "1.0",
                summary = "This app is useful because it is generic auth app so that we donot need to write auth code from scratch again and again"
        ),
        security = {
                @SecurityRequirement(
                        name = "bearerAuth"
                )
        }

)

@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",       //this indicate authorization bearer
        bearerFormat = "JWT"
)
public class APIDocConfig {





}
