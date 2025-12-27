package in.ashokit.api;

import in.ashokit.model.Customer;
import in.ashokit.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerRestController {

    @Autowired
    CustomerService service;

    @PostMapping(value="/api/publish")
    public ResponseEntity<String> publish(@RequestBody Customer customer){
        return new ResponseEntity<>(service.sendCustomer(customer), HttpStatus.CREATED);
    }

}
