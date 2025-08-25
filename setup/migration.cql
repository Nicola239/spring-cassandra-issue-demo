CREATE KEYSPACE IF NOT EXISTS test WITH REPLICATION = { 'class': 'SimpleStrategy', 'replication_factor': 1};

CREATE TABLE test.users
(
    id   INT,
    name TEXT,

    PRIMARY KEY (id)
);
