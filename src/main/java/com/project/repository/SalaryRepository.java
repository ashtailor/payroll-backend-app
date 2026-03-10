
package com.project.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.auth.SalarySlip;

public interface SalaryRepository extends JpaRepository<SalarySlip, Integer>
{

}
