package com.patterns.abstractfactory;

public interface DatabaseService {
    void connect();
    void disconnect();
    String query(String sql);
}
