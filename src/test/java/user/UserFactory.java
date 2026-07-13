package user;

import utils.PropertyReader;

public class UserFactory {
    public static User withAdminPermission() {
        return new User(PropertyReader.getProperty("saucedemo.user"),
                PropertyReader.getProperty("saucedemo.password"));
    }

    public static User withEmptyLoginPermission() {
        return new User("",
                PropertyReader.getProperty("saucedemo.password"));
    }

    public static User withEmptyPasswordPermission() {
        return new User(PropertyReader.getProperty("saucedemo.user"),
                "");
    }

    public static User withLockedPermission() {
        return new User(PropertyReader.getProperty("saucedemo.locked_user"),
                PropertyReader.getProperty("saucedemo.password"));
    }

    public static User withInvalidLoginPermission() {
        return new User(PropertyReader.getProperty("saucedemo.user").toUpperCase(),
                PropertyReader.getProperty("saucedemo.password"));
    }

}

//
//
//
//                {"Standard_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service"}