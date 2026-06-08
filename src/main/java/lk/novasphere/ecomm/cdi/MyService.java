package lk.novasphere.ecomm.cdi;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.Serializable;

@ApplicationScoped
public class MyService implements Serializable {
    public void doSomething() {
        System.out.println("MyService do-Something..." + this);
    }
}
