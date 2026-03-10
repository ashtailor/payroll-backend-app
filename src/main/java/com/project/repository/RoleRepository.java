package com.project.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.auth.Role;

public interface RoleRepository extends JpaRepository<Role, Integer>
{
	
}
