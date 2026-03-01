package com.innova.demo.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.innova.demo.entity.Role;
import com.innova.demo.repository.RoleRepository;
import com.innova.demo.service.RoleService;


@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Role createRole(Role role) {
        if (role == null) {
            throw new RuntimeException("Role cannot be null");
        }
        return roleRepository.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role getRoleById(Long id) {
        if (id == null) {
            throw new RuntimeException("Role id cannot be null");
        }
        return roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found"));
    }

    @Override
    public Role updateRole(Long id, Role role){
        Role existing = getRoleById(id);
        existing.setName(role.getName());
        return roleRepository.save(existing);
    }
    
    @Override 
    public void deleteRole(Long id){
        if (id == null) {
            throw new RuntimeException("Role id cannot be null");
        }
        roleRepository.deleteById(id);
    }
    
}
