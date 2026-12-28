package vergiesky.belajar_spring_dasar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vergiesky.belajar_spring_dasar.data.Foo;

public class PrimaryTest {

    private ApplicationContext applicationContext;


    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(PrimaryConfiguration.class);
    }

    @Test
    void testGetPrimary() {
        Foo foo1 = applicationContext.getBean(Foo.class);
        Foo foo2 = applicationContext.getBean("foo1", Foo.class);
        Foo foo3 = applicationContext.getBean("foo2", Foo.class);

        Assertions.assertSame(foo1, foo2);
        Assertions.assertNotSame(foo2, foo3);
    }
}
