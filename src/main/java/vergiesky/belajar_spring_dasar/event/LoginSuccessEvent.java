package vergiesky.belajar_spring_dasar.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import vergiesky.belajar_spring_dasar.data.User;

public class LoginSuccessEvent extends ApplicationEvent {

    @Getter
    private final User user;

    public LoginSuccessEvent(User user) {
        super(user);
        this.user = user;
    }
}
