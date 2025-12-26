package br.com.codexlab.baas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.codexlab.baas.dto.OrganizationResponseDTO;
import br.com.codexlab.baas.repository.OrganizationRepository;

@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    public OrganizationService(OrganizationRepository organizationRepository) {
        this.organizationRepository = organizationRepository;
    }
    
    public List<OrganizationResponseDTO> listOrganizations() {
        return organizationRepository.findAll()
            .stream()
            .map(organization -> new OrganizationResponseDTO(organization))
            .toList();
    }

    public void createOrganization() {
        
    }
}
