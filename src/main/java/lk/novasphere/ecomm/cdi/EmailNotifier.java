package lk.novasphere.ecomm.cdi;

import jakarta.enterprise.context.Dependent;
import lk.novasphere.ecomm.annotation.Email;

@Email
@Dependent
public class EmailNotifier implements  NotificationService {
    @Override
    public void notify(String message) {
        System.out.println("EmailNotifier : Sending email...: " + message);
    }
}
