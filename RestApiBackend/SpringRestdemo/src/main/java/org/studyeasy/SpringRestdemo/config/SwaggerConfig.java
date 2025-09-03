package org.studyeasy.SpringRestdemo.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@Configuration
@OpenAPIDefinition(

    info = @Info(
        title="Demo API",
        version ="Versions 1.0",
        contact=@Contact(
            name="Lavisha" , email="Lavisha@gmail.com",url="http://studyeasy.org"
        ),
        license = @License(
            name = "Apache 2.0",url="https://www.pache.org/licences/LICENSE-2.0"
        ),
        termsOfService = "https://stydyeasy/TOS",
        description = "Spring Boot Restful API By Lavisha"
        
        )
    

)
public class SwaggerConfig {}
