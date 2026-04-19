package org.example.customerservice.service;


import lombok.RequiredArgsConstructor;
import org.example.customerservice.customerservice.dto.CustomerRequestDTO;
import org.example.customerservice.customerservice.dto.CustomerResponseDTO;
import org.example.customerservice.entity.Customer;
import org.example.customerservice.exception.ResourceNotFoundException;
import org.example.customerservice.repository.CustomerRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CustomerResponseDTO register(CustomerRequestDTO dto) {
        Customer customer = Customer.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        repository.save(customer);

        return mapToResponse(customer);
    }

    public CustomerResponseDTO getById(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return mapToResponse(customer);
    }

    public CustomerResponseDTO login(LoginDTO dto) {
        Customer customer = repository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("email or password incorrect"));

        if (!passwordEncoder.matches(dto.getPassword(), customer.getPassword())) {
            throw new RuntimeException("email or password incorrect");
        }

        return mapToResponse(customer);
    }

    private CustomerResponseDTO mapToResponse(Customer customer) {
        return CustomerResponseDTO.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .build();
    }

}

