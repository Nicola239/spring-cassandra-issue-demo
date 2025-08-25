## Spring Data Cassandra Issue Demo
This project is created as an example to easily reproduce the problem with prepared statement caching in 
Spring Data Cassandra library.

### Project structure
- Directory `src` contains the test application code
- Directory `setup` contains files which are needed to set up the testing environment

### Steps to reproduce the issue
- Create a docker-compose yaml from `setup/cassandra-compose-template.yaml`. To do it you just need to substitute an appropriate
  path to a cassandra configuration file (`setup/cassandra.yaml`).

  Custom `cassandra.yaml` is needed to enable audit logging, which allows us to see all the Cassandra queries.
- Start a container, execute the script from `setup/migration.cql` to create the required keyspace and table.
- Attach to container to get access to its logs
- Run the Spring Boot application, wait for it to complete, inspect Cassandra logs.
  You'll see that for each `SELECT/UPDATE/DELETE` statement, a `PREPARE` statement is also executed.
  Log entries will look like this:
  ```
  cassandra  | ... |type:PREPARE_STATEMENT|category:PREPARE|ks:test|scope:users|operation:INSERT INTO users (id,name) VALUES (?,?)
  cassandra  | ... |type:UPDATE|category:DML|ks:test|scope:users|operation:INSERT INTO users (id,name) VALUES (?,?)
  ```
  
  In total, 30 `PREPARE` statements will be logged, along with `SELECT`,`UPDATE` and `DELETE` (10 of each)
- Now you can disable `ObservableCqlSessionFactoryBean` creation and run the application again. Log entries should
  contain a correct number of statements - 10 of `SELECT`/`UPDATE`/`DELETE` and 3 `PREPARE`.
