package com.pratiknidhi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pratiknidhi.entity.Role;

public interface RoleRepository
        extends JpaRepository<Role, Long> {
}
