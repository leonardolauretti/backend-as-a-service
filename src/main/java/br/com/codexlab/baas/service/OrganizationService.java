package br.com.codexlab.baas.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.codexlab.baas.dto.OrganizationCreateRequestDTO;
import br.com.codexlab.baas.dto.OrganizationResponseDTO;
import br.com.codexlab.baas.entity.Organization;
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

    public OrganizationResponseDTO createOrganization(OrganizationCreateRequestDTO data) {
        Organization organization = new Organization();
        organization.setName(data.getName());
        organization.setLabel(data.getLabel());
        Organization saved = organizationRepository.save(organization);
        return new OrganizationResponseDTO(saved);
    }

    public void deleteOrganization(String id) {
        organizationRepository.deleteById(UUID.fromString(id));
    }
}
