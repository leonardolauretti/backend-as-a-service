package br.com.codexlab.baas.service;

import org.springframework.stereotype.Service;

import br.com.codexlab.baas.repository.RoleRepository;

@Service
public class RoleService {
    
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
}
