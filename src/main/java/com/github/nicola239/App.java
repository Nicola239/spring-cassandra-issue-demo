package com.github.nicola239;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class App {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(App.class, args);
        try {
            TestQueriesExecutor queriesExecutor = context.getBean(TestQueriesExecutor.class);
            queriesExecutor.testInsertUsers();
            queriesExecutor.testSelectUsers();
            queriesExecutor.testDeleteUsers();
        }
        finally {
            SpringApplication.exit(context);
        }
    }

}
