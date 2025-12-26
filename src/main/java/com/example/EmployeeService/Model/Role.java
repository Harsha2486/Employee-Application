package com.example.EmployeeService.Model;

import java.util.Set;

public enum Role {

    ADMIN(Set.of(Permissions.EMPLOYEE_CREATE,Permissions.EMPLOYEE_READ,Permissions.EMPLOYEE_UPDATE,Permissions.EMPLOYEE_DELETE)),
    USER(Set.of(Permissions.EMPLOYEE_READ));

    private final Set<Permissions> permissions;


    Role(Set<Permissions> permissions) {
        this.permissions = permissions;
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
