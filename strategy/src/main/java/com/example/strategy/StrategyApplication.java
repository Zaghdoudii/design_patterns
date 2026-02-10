package com.example.strategy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale démontrant le Design Pattern Strategy.
 *
 * Le pattern Strategy permet de définir une famille d'algorithmes,
 * de les encapsuler et de les rendre interchangeables.
 */
@SpringBootApplication
public class StrategyApplication {

    public static void main(String[] args) {
        SpringApplication.run(StrategyApplication.class, args);
    }
}
