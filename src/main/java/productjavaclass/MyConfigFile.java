package productjavaclass;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfigFile {
    @Bean
    public ProductManagerDao pm(){
        return new ProductManager();
    }
    @Bean
    public ProductService ps(ProductManager pm)
    {
        return new ProductService(pm);
    }

}
