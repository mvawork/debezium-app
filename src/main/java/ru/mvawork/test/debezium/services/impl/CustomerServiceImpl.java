package ru.mvawork.test.debezium.services.impl;

import io.debezium.data.Envelope;
import org.springframework.stereotype.Service;
import ru.mvawork.test.debezium.services.CustomerService;

import java.util.Map;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Override
    public void replicateData(Map<String, Object> payload, Envelope.Operation operation) {

    }
}
