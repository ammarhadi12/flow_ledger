package com.flowledger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class FlowLedgerApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlowLedgerApplication.class, args);
    }
}
