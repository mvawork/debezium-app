package ru.mvawork.test.debezium.services;

import io.debezium.data.Envelope;

import java.util.Map;

public interface CustomerService {

    void replicateData(Map<String, Object> payload, Envelope.Operation operation);
}
