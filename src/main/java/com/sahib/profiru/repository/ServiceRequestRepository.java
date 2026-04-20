package com.sahib.profiru.repository;

import com.sahib.profiru.entity.ServiceRequest;
import com.sahib.profiru.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Integer> {
    List<ServiceRequest> findByClient(User client);
}