package mx.avecias.cfdiave;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CfdiaveApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(CfdiaveApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Aplicacion inciada");
    }

}
