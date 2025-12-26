package br.com.codexlab.baas.service;

import org.springframework.stereotype.Service;

import br.com.codexlab.baas.repository.PermissionRepository;

@Service
public class PermissionService {
    
    private final PermissionRepository permissionRepository;

    public PermissionService(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }
}
