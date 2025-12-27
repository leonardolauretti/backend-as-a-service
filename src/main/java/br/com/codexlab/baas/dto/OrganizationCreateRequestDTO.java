package br.com.codexlab.baas.dto;

import jakarta.validation.constraints.NotBlank;

public class OrganizationCreateRequestDTO {
    
    @NotBlank
    private String name;

    @NotBlank
    private String label;

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }
}
