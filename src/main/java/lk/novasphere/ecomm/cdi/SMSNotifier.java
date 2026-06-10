package lk.novasphere.ecomm.cdi;

import jakarta.enterprise.context.Dependent;
import lk.novasphere.ecomm.annotation.SMS;

@SMS
@Dependent
public class SMSNotifier implements NotificationService{
    @Override
    public void notify(String message) {
        System.out.println("SMSNotifier : Sending SMS...: " + message);
    }
}
