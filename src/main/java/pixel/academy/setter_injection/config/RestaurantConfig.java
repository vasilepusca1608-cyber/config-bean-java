package pixel.academy.setter_injection.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import pixel.academy.setter_injection.common.Chef;
import pixel.academy.setter_injection.common.GreekChef;

@Configuration
public class RestaurantConfig {

    @Bean("greekRestaurantChef")
    public Chef greekChef() {
        return new GreekChef();
    }
}
