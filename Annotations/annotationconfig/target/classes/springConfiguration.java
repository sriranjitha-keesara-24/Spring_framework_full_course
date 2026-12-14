import org.springframework.context.annotation.Configuration;

import com.annotations.Product;

@Configuration
public class springConfiguration {

    @Bean(name = "product")
    public Product getProductDetails() {
        Product product = new Product();
        product.setProductId(57);
        product.setProductName("ranjitha");
        product.setPrice(50000.0);
        return product;
    }
}
