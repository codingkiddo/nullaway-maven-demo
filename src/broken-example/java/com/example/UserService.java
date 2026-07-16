package com.example;

import javax.annotation.Nullable;

public class UserService {

    public int getNameLength(@Nullable String name) {
        return name.length(); // NullAway should fail here
    }
}
