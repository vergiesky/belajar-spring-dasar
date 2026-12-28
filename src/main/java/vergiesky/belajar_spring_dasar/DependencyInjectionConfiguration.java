package vergiesky.belajar_spring_dasar;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vergiesky.belajar_spring_dasar.data.Bar;
import vergiesky.belajar_spring_dasar.data.Foo;
import vergiesky.belajar_spring_dasar.data.FooBar;

@Configuration
public class DependencyInjectionConfiguration {

    @Bean
    public Foo foo() {
        return new Foo();
    }

    @Bean
    public Bar bar() {
        return new Bar();
    }

    @Bean
    public FooBar fooBar(@Qualifier("foo") Foo foo, Bar bar) {
        return new FooBar(foo, bar);
    }

}
