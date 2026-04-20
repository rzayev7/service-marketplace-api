package com.sahib.profiru.controller;

import com.sahib.profiru.dto.CreateServiceRequestDto;
import com.sahib.profiru.entity.ServiceRequest;
import com.sahib.profiru.exception.UnauthorizedException;
import com.sahib.profiru.service.ServiceRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ServiceRequestController {

    @Autowired
    private ServiceRequestService serviceRequestService;

    public ServiceRequestController(ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }

    @PostMapping("/requests")
    public ServiceRequest createService(@Valid @RequestBody CreateServiceRequestDto dto, Principal principal) {
        if (principal == null) {
            throw new UnauthorizedException("User is not authenticated");
        }

        String userEmail = principal.getName();
        return serviceRequestService.createRequest(dto,userEmail);
    }
    @GetMapping("/requests")
    public List<ServiceRequest> getServiceRequests() {
        return serviceRequestService.getAllRequests();
    }

    @GetMapping("/requests/{id}")
    public ServiceRequest getServiceRequest(@PathVariable Long id, Principal principal) {
        if (principal == null) {
            throw new UnauthorizedException("User is not authenticated");
        }
        return serviceRequestService.getRequestById(id,principal.getName());
    }

}
