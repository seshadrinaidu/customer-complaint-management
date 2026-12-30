package com.msn.customer_complaint_management.service;

import com.msn.customer_complaint_management.entity.CustomerEntity;
import com.msn.customer_complaint_management.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerComplaintServiceImpl implements CustomerComplaintService{
    @Autowired
    CustomerRepo customerRepo;
    @Override
    public CustomerEntity createComplaint(CustomerEntity customerEntity) {
        return customerRepo.save(customerEntity);
    }

    @Override
    public List<CustomerEntity> getAllComplaints() {
        return customerRepo.findAll();
    }

    @Override
    public CustomerEntity getComplaintsById(Long id) {
        return customerRepo.findById(id).get();
    }

    @Override
    public CustomerEntity updateComplaintById( CustomerEntity customerEntity,Long id) {
        CustomerEntity customerEntity1=getComplaintsById(id);
        customerEntity1.setCustomerName(customerEntity.getCustomerName());
        customerEntity1.setEmail(customerEntity.getEmail());
        customerEntity1.setComplaintTitle(customerEntity.getComplaintTitle());
        customerEntity1.setDescription(customerEntity.getDescription());
        customerEntity1.setPriority(customerEntity.getPriority());
        customerEntity1.setComplaintDate(customerEntity.getComplaintDate());
        customerEntity1.setStatus(customerEntity.getStatus());
        return customerRepo.save(customerEntity1);
    }

    @Override
    public void deleteComplaintById(Long id) {
        customerRepo.deleteById(id);

    }
}
