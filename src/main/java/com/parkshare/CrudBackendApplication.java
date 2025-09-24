package com.parkshare;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.parkshare.model.ParkingSlot;
import com.parkshare.repository.ParkingSlotRepository;
import com.parkshare.repository.UserRepository;
import com.parkshare.model.UserAccount;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class CrudBackendApplication {
    public static void main(String[] args) { SpringApplication.run(CrudBackendApplication.class, args); }

    @Bean WebMvcConfigurer corsConfigurer() { return new WebMvcConfigurer(){
        @Override public void addCorsMappings(CorsRegistry registry){
            registry.addMapping("/**").allowedMethods("*").allowedOrigins("*").allowedHeaders("*");
        }
    }; }

    @Bean CommandLineRunner seed(ParkingSlotRepository slots, UserRepository users){
        return args -> {
            if (slots.count()==0){
                slots.save(new ParkingSlot(null, "Downtown A1", "Small", true, 150.0));
                slots.save(new ParkingSlot(null, "Mall B2", "Medium", true, 200.0));
                slots.save(new ParkingSlot(null, "Airport C3", "Large", true, 300.0));
            }
            if (users.findByEmail("admin@parkshare.local").isEmpty()){
                var enc = new BCryptPasswordEncoder();
                users.save(new UserAccount(null, "Admin", "admin@parkshare.local", enc.encode("admin123"), "ADMIN"));
            }
        }; }
}

