package org.example.customerservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.customerservice.customerservice.dto.CustomerRequestDTO;
import org.example.customerservice.customerservice.dto.CustomerResponseDTO;
import org.example.customerservice.customerservice.dto.LoginDTO;
import org.example.customerservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping("/register")
    public CustomerResponseDTO register(@RequestBody CustomerRequestDTO dto) {
        return service.register(dto);
    }

    @GetMapping("/{id}")
    public CustomerResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }


}
