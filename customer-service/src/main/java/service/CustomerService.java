package service;

import com.api.customerservice.dto.CustomerDto;
import com.api.customerservice.entity.Customer;
import com.api.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerDto createCustomer(CustomerDto customerDto) {

        Customer customer = new Customer();
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setPhone(customerDto.getPhone());

        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerDto(
                savedCustomer.getId(),
                savedCustomer.getName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhone()
        );
    }

    public CustomerDto getCustomerById(int id) {

        Customer customer = customerRepository.findById(id).orElse(null);

        if (customer == null) {
            return null;
        }

        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}