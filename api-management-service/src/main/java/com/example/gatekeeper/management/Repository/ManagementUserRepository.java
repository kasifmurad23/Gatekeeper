package com.example.gatekeeper.management.Repository;

import com.example.gatekeeper.management.Entity.ManagementUsers;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ManagementUserRepository extends JpaRepository<ManagementUsers, Long> {

    Optional<ManagementUsers> findByUsername(String username);

    Optional<ManagementUsers> findByOrganizationId(Long organizationId);

    boolean existsByUsername(String username);

}
