package com.example.JWT.services;

import com.example.JWT.models.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private List<User> store = new ArrayList<>();

    public UserService(){
        store.add(new User(UUID.randomUUID().toString(), "Priyanka Kushwaha", "priyanka@gamil.com"));
        store.add(new User(UUID.randomUUID().toString(), "Prabha Kushwaha", "prabha@gamil.com"));
        store.add(new User(UUID.randomUUID().toString(), "Praveen Kushwaha", "praveen@gamil.com"));
        store.add(new User(UUID.randomUUID().toString(), "Avyay Kushwaha", "avyay@gamil.com"));

    }

    public List<User> getUsers(){
        return this.store;
    }
}
