package nimie_login.service;

import nimie_login.model.Pengguna;
import nimie_login.model.Admin;
import nimie_login.model.Owner;

public class UserFactoryConfig {

    public static UserFactory createFactory() {
        UserFactory factory = new UserFactory();

        factory.registerRole("pengguna", Pengguna::new);
        factory.registerRole("admin", Admin::new);
        factory.registerRole("owner", Owner::new);

        return factory;
    }
}