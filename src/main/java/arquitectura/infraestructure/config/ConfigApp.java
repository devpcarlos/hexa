package arquitectura.infraestructure.config;

import arquitectura.app.impl.UseCaseImpl;
import arquitectura.app.port.Input;
import arquitectura.app.port.Output;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigApp {

//    @Bean
//    public Input input(Output output) {
//        return new Input(output);
//    }

    @Bean
    public UseCaseImpl useCase(Output output) {
        return new UseCaseImpl(output);
    }
}
