package vergiesky.belajar_spring_dasar;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vergiesky.belajar_spring_dasar.service.MerchantServiceImpl;

@Configuration
@Import(MerchantServiceImpl.class)
public class InheritanceConfiguration {
}
