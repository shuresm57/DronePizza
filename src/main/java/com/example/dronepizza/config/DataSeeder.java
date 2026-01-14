package com.example.dronepizza.config;

import com.example.dronepizza.entity.Pizza;
import com.example.dronepizza.entity.Station;
import com.example.dronepizza.repository.PizzaRepository;
import com.example.dronepizza.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final StationRepository stationRepository;
    private final PizzaRepository pizzaRepository;

    @Bean
    ApplicationRunner initDatabase() {
        return args -> {
            // Sørg for at kun seed hvis databasen er tom
            if (stationRepository.count() == 0) {
                // Centrum København: 55°41'N 12°34'E (55.6833, 12.5667)
                // Tilføj 3 stationer rundt om København
                
                Station station1 = new Station();
                station1.setLatitude(BigDecimal.valueOf(55.6833)); // Centrum København
                station1.setLongitude(BigDecimal.valueOf(12.5667));
                
                Station station2 = new Station();
                station2.setLatitude(BigDecimal.valueOf(55.6950)); // Nordvest fra centrum
                station2.setLongitude(BigDecimal.valueOf(12.5350));
                
                Station station3 = new Station();
                station3.setLatitude(BigDecimal.valueOf(55.6650)); // Syd fra centrum
                station3.setLongitude(BigDecimal.valueOf(12.5900));
                
                stationRepository.save(station1);
                stationRepository.save(station2);
                stationRepository.save(station3);
                
                System.out.println("Seeded 3 stations around Copenhagen");
            }

            if (pizzaRepository.count() == 0) {
                // Tilføj 5 pizzaer
                Pizza pizza1 = new Pizza();
                pizza1.setTitel("Margherita");
                pizza1.setPris(85);
                
                Pizza pizza2 = new Pizza();
                pizza2.setTitel("Pepperoni");
                pizza2.setPris(95);
                
                Pizza pizza3 = new Pizza();
                pizza3.setTitel("Hawaii");
                pizza3.setPris(105);
                
                Pizza pizza4 = new Pizza();
                pizza4.setTitel("Quattro Stagioni");
                pizza4.setPris(115);
                
                Pizza pizza5 = new Pizza();
                pizza5.setTitel("Vegetariana");
                pizza5.setPris(98);
                
                pizzaRepository.save(pizza1);
                pizzaRepository.save(pizza2);
                pizzaRepository.save(pizza3);
                pizzaRepository.save(pizza4);
                pizzaRepository.save(pizza5);
                
                System.out.println("Seeded 5 pizzas");
            }
        };
    }
}