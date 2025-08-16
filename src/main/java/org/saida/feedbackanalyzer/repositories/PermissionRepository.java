package org.saida.feedbackanalyzer.repositories;

import org.saida.feedbackanalyzer.models.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long>{

}
