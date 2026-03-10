package com.project.auth;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.project.repository.RoleRepository;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class RoleController 
{
	@Autowired
	RoleRepository roleRepository;
	
	@PostMapping("/role/save")
	public ResponseEntity<String> saveRole(@RequestBody Role role)
	{
		roleRepository.save(role);
		return ResponseEntity.ok("Role saved successfully");
	}

	@GetMapping("/get/role")
	public ResponseEntity<List<Role>> getRole()
	{
		List<Role> role = roleRepository.findAll();
		return ResponseEntity.ok(role);
	}
	
	@GetMapping("/get/role/{id}")
	public Role getRoleById(@PathVariable Integer id)
	{
		Optional<Role> roleId = roleRepository.findById(id);
		Role role = roleId.get();
		return role;
	}
	
	
	
}
