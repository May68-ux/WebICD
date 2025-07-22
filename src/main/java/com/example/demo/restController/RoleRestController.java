package com.example.demo.restController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.DMRoleAuthorization;
import com.example.demo.model.DMRoles;
import com.example.demo.services.business.login.DMRoleAuthorizationService;
import com.example.demo.services.business.login.DMRolesService;

@RestController
@RequestMapping("/api/admin/roles")
public class RoleRestController {

    private final DMRolesService rolesService;
    private final DMRoleAuthorizationService authorService;

    public RoleRestController(DMRolesService rolesService, DMRoleAuthorizationService authorService) {
        this.rolesService = rolesService;
        this.authorService = authorService;
    }

    @GetMapping
    public List<DMRoles> listRoles() {
        return rolesService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DMRoles> getRole(@PathVariable Integer id) {
        DMRoles role = rolesService.findByID(id);
        if (role == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(role);
    }

    @PostMapping
    public ResponseEntity<DMRoles> createRole(@RequestBody DMRoles role,
                                              @RequestParam(required = false) List<String> permissionIds) {
        List<DMRoleAuthorization> permissions = new ArrayList<>();
        if (permissionIds != null) {
            for (String pid : permissionIds) {
                DMRoleAuthorization perm = authorService.findByID(pid);
                if (perm != null) {
                    perm.setRole(role);
                    permissions.add(perm);
                }
            }
        }
        role.setPermissions(permissions);
        DMRoles saved = rolesService.create(role);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DMRoles> updateRole(@PathVariable Integer id, @RequestBody DMRoles roleDetails,
                                              @RequestParam(required = false) List<String> permissionIds) {
        DMRoles role = rolesService.findByID(id);
        if (role == null) {
            return ResponseEntity.notFound().build();
        }
        role.setRoleName(roleDetails.getRoleName());
        List<DMRoleAuthorization> permissions = new ArrayList<>();
        if (permissionIds != null) {
            for (String pid : permissionIds) {
                DMRoleAuthorization perm = authorService.findByID(pid);
                if (perm != null) {
                    perm.setRole(role);
                    permissions.add(perm);
                }
            }
        }
        role.setPermissions(permissions);
        DMRoles updated = rolesService.save(role);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer id) {
        DMRoles role = rolesService.findByID(id);
        if (role == null) {
            return ResponseEntity.notFound().build();
        }
        rolesService.delete(role);
        return ResponseEntity.noContent().build();
    }
}

