package com.example.clientservice;

import com.example.clientservice.entities.Client;
import com.example.clientservice.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ClientRepository clientRepository) {
        return args -> {
            clientRepository.saveAll(java.util.Arrays.asList(
                    new Client(null, "Alice Dupont", 28f),
                    new Client(null, "Bob Martin", 35f),
                    new Client(null, "Clara Bernard", 42f),
                    new Client(null, "David Leclerc", 31f),
                    new Client(null, "Emma Rousseau", 26f),
                    new Client(null, "Francois Dubois", 39f),
                    new Client(null, "Gabrielle Moreau", 33f),
                    new Client(null, "Henri Laurent", 45f),
                    new Client(null, "Isabelle Simon", 29f),
                    new Client(null, "Jean Lefebvre", 38f)
            ));
            System.out.println("✓ Client data inserted successfully!");
        };
    }

}
