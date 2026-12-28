package vergiesky.belajar_spring_dasar;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import vergiesky.belajar_spring_dasar.data.MultiFoo;

@Configuration
@ComponentScan({
        "vergiesky.belajar_spring_dasar.service",
        "vergiesky.belajar_spring_dasar.repository",
        "vergiesky.belajar_spring_dasar.configuration"
})
@Import(MultiFoo.class)
public class ComponentConfiguration {
}
