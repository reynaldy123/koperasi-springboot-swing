package com.koperasi.app;

import com.koperasi.app.ui.PinjamanFrame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import javax.swing.SwingUtilities;

@SpringBootApplication
public class KoperasiApplication {
    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");
        SpringApplication.run(KoperasiApplication.class, args);
    }

    @Bean
    CommandLineRunner tampilkanAplikasi(ConfigurableApplicationContext context) {
        return args -> SwingUtilities.invokeLater(() ->
            context.getBean(PinjamanFrame.class).setVisible(true)
        );
    }
}
