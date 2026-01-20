package com.microservice.pkg;

import com.microservice.pkg.CloudApiGetway.CloudApiGateway.src.main.java.CloudApiGatewayApplication;
import com.microservice.pkg.EurekaRepository.EurekaRepository.src.main.java.com.eureka.EurekaRepository.EurekaRepositoryApplication;
import com.microservice.pkg.UserRepository.UserRepository.src.main.java.com.user.UserRepository.UserRepositoryApplication;
import com.microservice.pkg.ContactRepository.ContactRepository.src.main.java.com.contact.ContactRepository.ContactRepositoryApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import({
        CloudApiGatewayApplication.class,
        ContactRepositoryApplication.class,
        EurekaRepositoryApplication.class,
        UserRepositoryApplication.class})
public class MicroserviceProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroserviceProjectApplication.class, args);
    }

}