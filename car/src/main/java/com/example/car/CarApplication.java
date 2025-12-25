package com.example.car;

import com.example.car.entities.Car;
import com.example.car.repositories.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableDiscoveryClient
public class CarApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);
        restTemplate.setRequestFactory(requestFactory);
        return restTemplate;
    }

    @Bean
    CommandLineRunner init(CarRepository carRepository) {
        return args -> {
            carRepository.saveAll(java.util.Arrays.asList(
                    new Car(null, "Toyota", "Corolla", "ABC-123", 1L),
                    new Car(null, "Honda", "Civic", "DEF-456", 2L),
                    new Car(null, "BMW", "X5", "GHI-789", 3L),
                    new Car(null, "Mercedes", "C-Class", "JKL-012", 4L),
                    new Car(null, "Audi", "A4", "MNO-345", 5L),
                    new Car(null, "Volkswagen", "Golf", "PQR-678", 6L),
                    new Car(null, "Ford", "Focus", "STU-901", 7L),
                    new Car(null, "Peugeot", "308", "VWX-234", 8L),
                    new Car(null, "Renault", "Clio", "YZA-567", 9L),
                    new Car(null, "Tesla", "Model 3", "BCD-890", 10L)
            ));
            System.out.println("✓ Car data inserted successfully!");
        };
    }
}
