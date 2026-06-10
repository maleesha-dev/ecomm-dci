package lk.novasphere.ecomm.cdi;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

//@ApplicationScoped
@Dependent
public class MyService {
    public void doSomething() {
        System.out.println("MyService doSomething..." + this);
    }
}
