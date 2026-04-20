package com.sahib.profiru.service;

import com.sahib.profiru.dto.CreateServiceRequestDto;
import com.sahib.profiru.entity.RequestStatus;
import com.sahib.profiru.entity.ServiceRequest;
import com.sahib.profiru.entity.User;
import com.sahib.profiru.exception.ForbiddenException;
import com.sahib.profiru.exception.ResourceNotFoundException;
import com.sahib.profiru.repository.ServiceRequestRepository;
import com.sahib.profiru.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServiceRequestService {
        private final ServiceRequestRepository serviceRequestRepository;
        private final UserRepository userRepository;
        public ServiceRequestService(ServiceRequestRepository serviceRequestRepository, UserRepository userRepository) {
            this.serviceRequestRepository = serviceRequestRepository;
            this.userRepository = userRepository;
        }
        public ServiceRequest createRequest(CreateServiceRequestDto dto, String userEmail ) {
            User user = userRepository.findByEmail(userEmail);
            if (user == null) {
                throw new ResourceNotFoundException("User not found");
            }
            ServiceRequest serviceRequest = new ServiceRequest();
            serviceRequest.setTitle(dto.getTitle());
            serviceRequest.setDescription(dto.getDescription());
            serviceRequest.setBudget(dto.getBudget());
            serviceRequest.setStatus(RequestStatus.OPEN);
            serviceRequest.setCreatedAt(LocalDateTime.now());
            serviceRequest.setClient(user);
            return serviceRequestRepository.save(serviceRequest);
        }
        public List<ServiceRequest> getAllRequests(){
            return serviceRequestRepository.findAll();
        }

        public ServiceRequest getRequestById(Long id,String email){
            ServiceRequest request = serviceRequestRepository.findById(Math.toIntExact(id))
                    .orElseThrow(() -> new ResourceNotFoundException("Request not found"));
            if (!request.getClient().getEmail().equals(email)) {
                throw new ForbiddenException("Access denied");
            }
            return request;
        }

}
