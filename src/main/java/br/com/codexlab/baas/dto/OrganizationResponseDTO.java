package br.com.codexlab.baas.dto;

import java.util.UUID;

import br.com.codexlab.baas.entity.Organization;

public class OrganizationResponseDTO {

    private UUID id;
    private String name;
    private String label;

    public OrganizationResponseDTO(Organization organization) {
        this.id = organization.getId();
        this.name = organization.getName();
        this.label = organization.getLabel();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }
}
