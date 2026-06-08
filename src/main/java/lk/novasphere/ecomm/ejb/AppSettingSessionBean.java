package lk.novasphere.ecomm.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;
import lk.novasphere.ecomm.cdi.MyService;
import lk.novasphere.ecomm.ejb.remote.AppSetting;

@Singleton
public class AppSettingSessionBean implements AppSetting {

    @Inject
    private MyService myService;


    @Override
    public String getName() {
        myService.doSomething();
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
