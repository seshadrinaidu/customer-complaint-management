package com.msn.customer_complaint_management.controller;

import com.msn.customer_complaint_management.entity.CustomerEntity;
import com.msn.customer_complaint_management.service.CustomerComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// BASE : http://localhost:8431/complaints
@RequestMapping("/complaints")
public class ComplaintController {

    @Autowired
    CustomerComplaintService customerComplaintService;

    // POST : http://localhost:8431/complaints
    @PostMapping
    CustomerEntity createComplaint(@RequestBody CustomerEntity customerEntity) {
        return customerComplaintService.createComplaint(customerEntity);
    }

    // GET : http://localhost:8431/complaints
    @GetMapping
    List<CustomerEntity> getAllComplaints() {
        return customerComplaintService.getAllComplaints();
    }

    // GET : http://localhost:8431/complaints/getComplaintsById/{id}
    @GetMapping("/getComplaintsById/{id}")
    CustomerEntity getComplaintsById(@PathVariable("id") Long id) {
        return customerComplaintService.getComplaintsById(id);
    }

    // PUT : http://localhost:8431/complaints/updateComplaintById/{id}
    @PutMapping("/updateComplaintById/{id}")
    CustomerEntity updateComplaintById(@PathVariable("id") Long id, @RequestBody CustomerEntity customerEntity) {
        return customerComplaintService.updateComplaintById(customerEntity, id);
    }

    // DELETE : http://localhost:8431/complaints/deleteComplaintById/{id}
    @DeleteMapping("/deleteComplaintById/{id}")
    String deleteComplaintById(@PathVariable("id") Long id) {
        customerComplaintService.deleteComplaintById(id);
        return "Complaint with ID " + id + " Deleted SuccessFully";
    }
}
