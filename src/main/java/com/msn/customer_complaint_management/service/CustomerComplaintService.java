package com.msn.customer_complaint_management.service;

import com.msn.customer_complaint_management.entity.CustomerEntity;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface CustomerComplaintService {
    CustomerEntity createComplaint(CustomerEntity customerEntity);
    List<CustomerEntity> getAllComplaints();
    CustomerEntity getComplaintsById(Long id);
    CustomerEntity updateComplaintById(CustomerEntity customerEntity,Long id);
    void deleteComplaintById(Long id);
}
