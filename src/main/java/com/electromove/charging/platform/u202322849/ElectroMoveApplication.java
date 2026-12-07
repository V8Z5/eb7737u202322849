package com.electromove.charging.platform.u202322849;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.context.annotation.Bean;
import java.time.*;

@SpringBootApplication @EnableJpaAuditing
public class ElectroMoveApplication {
    public static void main(String[] args) { SpringApplication.run(ElectroMoveApplication.class, args); }
    @Bean Clock businessClock() { return Clock.system(ZoneId.of("America/Lima")); }
}
