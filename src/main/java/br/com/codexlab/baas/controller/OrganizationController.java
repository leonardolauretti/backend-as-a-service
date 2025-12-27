package br.com.codexlab.baas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.codexlab.baas.dto.OrganizationCreateRequestDTO;
import br.com.codexlab.baas.dto.OrganizationResponseDTO;
import br.com.codexlab.baas.service.OrganizationService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/organizations")
public class OrganizationController {
    
    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @GetMapping()
    public List<OrganizationResponseDTO> listOrganizations() {
        return organizationService.listOrganizations();
    }

    @PostMapping()
    public OrganizationResponseDTO createOrganization(@RequestBody @Valid OrganizationCreateRequestDTO data) {
        return organizationService.createOrganization(data);
    }

    @DeleteMapping("/{id}")
    public void deleteOrganization(@PathVariable("id") String id) {
        organizationService.deleteOrganization(id);
    }
}
