package lk.novasphere.ecomm.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.Stateless;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import lk.novasphere.ecomm.annotation.Console;
import lk.novasphere.ecomm.annotation.Email;
import lk.novasphere.ecomm.annotation.SMS;
import lk.novasphere.ecomm.cdi.EmailNotifier;
import lk.novasphere.ecomm.cdi.MyService;
import lk.novasphere.ecomm.cdi.NotificationService;
import lk.novasphere.ecomm.cdi.SMSNotifier;
import lk.novasphere.ecomm.ejb.remote.AppSetting;

@Stateless
public class AppSettingSessionBean implements AppSetting {

    @Inject
    private MyService myService;

    @Inject
    @Email
    private NotificationService notificationService;

    @Inject
    @Console
    private Event<String> logEvent;

    @Override
    public String getName() {

        notificationService.notify("Hello, This is the app setting session bean");

        logEvent.fire("AppSettingSessionBean : getName");

        //myService.doSomething();
        return "E-comm EE App";
    }

    @Override
    public String getVersion() {
        return "1.0";
    }

    @Override
    public String getDescription() {
        return "This is the E-comm EE App setting bean";
    }
}
