package org.example.coursework.service;

import org.example.coursework.model.AppUser;
import org.example.coursework.model.Role;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserSession {
    private final AppUser user;
    private final List<Role> roles;

    public UserSession(AppUser user, List<Role> roles) {
        this.user = user;
        this.roles = new ArrayList<>(roles);
    }

    public AppUser getUser() {
        return user;
    }

    public List<Role> getRoles() {
        return Collections.unmodifiableList(roles);
    }

    public boolean hasRole(String roleName) {
        for (Role role : roles) {
            if (role.getName().equals(roleName)) {
                return true;
            }
        }

        return false;
    }
}
