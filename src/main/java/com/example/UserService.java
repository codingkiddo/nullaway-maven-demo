package com.example;

import javax.annotation.Nullable;

public class UserService {

//    public int getNameLength(@Nullable String name) {
//        return name.length(); // NullAway should fail here
//    }
    
    public int getNameLength(@Nullable String name) {
        if (name == null) {
            return 0;
        }
        return name.length();
    }
}

//package com.example;
//
//import javax.annotation.Nullable;
//
//public class UserService {
//
//    public int getNameLength(@Nullable String name) {
//        return name.length(); // NullAway should fail here
//    }
//}

//mvn -Pbroken clean compile
