package net.lemane;

import net.lemane.entities.Product;
import net.lemane.entities.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Stream;

@SpringBootApplication
public class DemoMvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoMvcApplication.class, args);
    }
    @Bean

    CommandLineRunner runner(ProductRepository productRepository){
        return args -> {
            Stream.of("computer","smart phone","printer")
                    .forEach(name->{
                        Product product=new Product();
                        product.setName(name);
                        product.setPrice(Math.random()>0.5?3000:5000);
                        product.setQuantity(Math.random()<0.5?30:56);
                        productRepository.save(product);
                        productRepository.findAll().forEach(p->{
                            System.out.println(p.toString());
                        });
                    });
        };

    }
}
