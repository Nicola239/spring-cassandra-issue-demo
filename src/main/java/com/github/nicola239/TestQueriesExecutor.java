package com.github.nicola239;

import com.github.nicola239.model.User;
import com.github.nicola239.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.stream.IntStream;

@Service
public class TestQueriesExecutor {
    private final UserRepository userRepository;

    public TestQueriesExecutor(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void testInsertUsers() {
        IntStream.range(0, 10).forEach(i -> {
            User user = new User();
            user.setId(i);
            user.setName("user-" + i);
            userRepository.insert(user);
        });
    }

    public void testSelectUsers() {
        IntStream.range(0, 10).forEach(userRepository::findById);
    }

    public void testDeleteUsers() {
        IntStream.range(0, 10).forEach(userRepository::deleteById);
    }

}
