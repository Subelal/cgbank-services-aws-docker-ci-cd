package com.cg.cgbank.data;

import com.cg.cgbank.entity.User;

import java.util.List;

import org.springframework.stereotype.Component;
@Component
public class UserRepository {


    public List<User> getListOfUser() {
     return    List.of(
                new User(Long.valueOf(1),"admin","admin"),
                new User(Long.valueOf(2),"user","user"),
                new User(Long.valueOf(3),"aaa","aaa"),
                new User(Long.valueOf(4),"bbb","bbb"),
                new User(Long.valueOf(5),"ccc","ccc"),
                new User(Long.valueOf(6),"ddd","ddd")
        );
    }
}
