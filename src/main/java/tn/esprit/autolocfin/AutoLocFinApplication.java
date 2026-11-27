package tn.esprit.autolocfin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@EnableScheduling
@SpringBootApplication
public class AutoLocFinApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoLocFinApplication.class, args);
    }


}