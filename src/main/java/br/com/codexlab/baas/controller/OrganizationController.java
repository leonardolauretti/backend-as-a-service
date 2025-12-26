package br.com.codexlab.baas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.codexlab.baas.dto.OrganizationResponseDTO;
import br.com.codexlab.baas.service.OrganizationService;

@RestController
@RequestMapping("/organizations")
public class OrganizationController {
    
    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @GetMapping
    public List<OrganizationResponseDTO> listOrganizations() {
        return organizationService.listOrganizations();
    }
}
