package in.ashokit.service;

import in.ashokit.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    @Value("${topic.name}")
    private String topicName;

    @Autowired
    KafkaTemplate<String, Customer> kafkaTemplate;

    public String sendCustomer(Customer customer) {
        kafkaTemplate.send(topicName, "spring", customer);
        return "customer data sent to kafka topic";
    }
}
