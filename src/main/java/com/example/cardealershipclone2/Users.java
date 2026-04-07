package com.example.cardealershipclone2;

import java.util.ArrayList;
import java.util.List;

public class Users {
    private static final List<com.example.cardealershipclone2.User> userList = new ArrayList<>();

    static {
        userList.add(new com.example.cardealershipclone2.User("tanios", "tanios123"));  // Tanios's account
        userList.add(new com.example.cardealershipclone2.User("ralph", "123456"));       // Ralph's account
        userList.add(new com.example.cardealershipclone2.User("hussein" , "1234"));      //hussein account
    }

    public static boolean validate(String username, String password) {
        for (com.example.cardealershipclone2.User u : userList) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}