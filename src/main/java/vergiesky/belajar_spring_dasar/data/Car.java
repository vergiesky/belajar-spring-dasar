package vergiesky.belajar_spring_dasar.data;

import lombok.Getter;
import org.springframework.stereotype.Component;
import vergiesky.belajar_spring_dasar.aware.IdAware;

@Component
public class Car implements IdAware {

    @Getter
    private  String id;

    @Override
    public void setId(String id) {
        this.id = id;
    }
}
