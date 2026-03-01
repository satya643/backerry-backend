package com.innova.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import com.innova.demo.entity.Role;
import com.innova.demo.service.RoleService;

@RestController
@RequestMapping("api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    //create 
    @PostMapping
    public Role createRole(@RequestBody Role role){
        return roleService.createRole(role);
    }

    //getall
    @GetMapping
    public List<Role> getAllRoles() {
        return roleService.getAllRoles();
    }

    //get by id

    @GetMapping("/{id}")
    public Role getRoleById(@PathVariable Long id){
        return roleService.getRoleById(id);
    }

    //update 
    @PutMapping("/{id}")
    public Role updateRole(@PathVariable Long id,  @RequestBody Role role){
        return roleService.updateRole(id, role);
    }

    @DeleteMapping("/{id}")
    public String deleteRole(@PathVariable Long id){
        roleService.deleteRole(id);
        return "Role Deleted successfully";
    }
}
