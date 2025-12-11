package com.example.lap9.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import com.example.lap9.dto.CustomerRequestDTO;
import com.example.lap9.dto.CustomerResponseDTO;

public interface CustomerService {
    
    // Simple list (legacy)
    List<CustomerResponseDTO> getAllCustomers();

    // Pagination
    Page<CustomerResponseDTO> getAllCustomers(int page, int size);

    // Sorting-only
    List<CustomerResponseDTO> getAllCustomers(Sort sort);

    // Pagination + Sorting
    Page<CustomerResponseDTO> getAllCustomers(int page, int size, Sort sort);
    
    CustomerResponseDTO getCustomerById(Long id);
    
    CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO);
    
    CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO requestDTO);
    
    void deleteCustomer(Long id);
    
    List<CustomerResponseDTO> searchCustomers(String keyword);
    List<CustomerResponseDTO> getCustomersByStatus(String status);
    List<CustomerResponseDTO> advancedSearch(String name, String email, String status);
    
    // Partial update (PATCH)
    // com.example.lap9.dto.CustomerResponseDTO partialUpdateCustomer(Long id, com.example.lap9.dto.CustomerUpdateDTO updateDTO);
}
