package com.project.auth;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.project.repository.EmployeeRepository;
import com.project.repository.SalaryRepository;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class SalaryController 
{
	@Autowired
	SalaryRepository salaryRepository;
	@Autowired
	EmployeeRepository employeeRepository;
	@Autowired
	SalaryAiService salaryAiService;
	
	@PostMapping("/api/saveSalary")
	public String saveSalary(@RequestBody SalarySlip requestSalary)
	{
		salaryRepository.save(requestSalary);
		String anyalzeSalary = salaryAiService.anyalzeSalary(requestSalary);
		System.out.println("Chatgpt response start");
		
		System.out.println("Anyalze Salary--> " + anyalzeSalary);
		System.out.println("Chatgpt response end");
		return "Employees salary saved";
	}
	
	
	@GetMapping("/get/employee/salary/{id}")
	public SalarySlip getSalaryId(@PathVariable Integer id)
	{
		Optional<SalarySlip> salaryId = salaryRepository.findById(id);
		SalarySlip salary = salaryId.get();
		return salary;		
	}
	
	@PostMapping("/api/employeeList")
	public ResponseEntity<String> saveEmployees(@RequestBody Employee requestEmp)
	{
		employeeRepository.save(requestEmp);
		return ResponseEntity.ok("Employees  saved succesfully!") ;
	}
	
	
	@GetMapping("/api/employees")
	public ResponseEntity<List<Employee>> getAllEmployees()
	{
		List<Employee> employee = employeeRepository.findAll();
		System.out.println("Employee Data...>" + employee);
		return ResponseEntity.ok(employee);
	}
	
	
	@GetMapping("/api/employee/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable Integer id )
	{
		Optional<Employee> emp = employeeRepository.findById(id);
		System.out.println("Recieved Id.."+ id);
		if(emp.isPresent())
		{
			return ResponseEntity.ok(emp.get());
		}
		else
		{
			return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/update/employee/{id}")
	public Employee updateEmployee(@PathVariable Integer id , @RequestBody Employee updatedEmployee)
	{ 
		Optional<Employee> employeeId = employeeRepository.findById(id);
		Employee employee = employeeId.get();
		employee.setEmail(updatedEmployee.getEmail());
		employee.setName(updatedEmployee.getName());
		employee.setRole(updatedEmployee.getRole());
		return employeeRepository.save(employee);
	}
	
	@DeleteMapping("/delete/employee/{id}")
	public String deleteEmployee(@PathVariable Integer id)
	{
		Optional<Employee> employeeId = employeeRepository.findById(id);
		if(employeeId.isPresent())
		{
			employeeRepository.deleteById(id);
			return "Employee deleted successfully";
		}
		else
		{
			return "Employee not found";
		}
	}
	
	@GetMapping("/salary/pdf/{id}")
	public ResponseEntity<byte[]> downloadPDFSalary(@PathVariable Integer id) 
	{
	    Optional<SalarySlip> salaryId = salaryRepository.findById(id);
	    if (salaryId.isEmpty()) 
	    {
	        return ResponseEntity.notFound().build();
	    }

	    SalarySlip salary = salaryId.get();
	    try 
	    {
	        ByteArrayOutputStream baos = new ByteArrayOutputStream();// box memory storage pdf file
	        PdfWriter pdfWriter = new PdfWriter(baos);
	        PdfDocument pdfDoc = new PdfDocument(pdfWriter);
	        Document document = new Document(pdfDoc);
	        
	        System.out.println("Salary: " + salary);
	        System.out.println(salary.getEmail());
	        System.out.println(salary.getMonth());
	        System.out.println(salary.getGrossSalary());
	        System.out.println(salary.getNetSalary());
	        
	        document.add(new Paragraph("Employee Pay Slip").setBold().setFontSize(18));
            document.add(new Paragraph("Email: " + (salary.getEmail() != null ? salary.getEmail() : "N/A")));
            document.add(new Paragraph("Month: " + (salary.getMonth() != null ? salary.getMonth() : "N/A")));
            document.add(new Paragraph("Gross Salary: " + (salary.getGrossSalary() != null ? salary.getGrossSalary().toString() : "0")));
            document.add(new Paragraph("Net Salary: " + (salary.getNetSalary() != null ? salary.getNetSalary().toString() : "0")));
	        document.close();

	        return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=salary_" + id + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(baos.toByteArray());

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.internalServerError().build();
	    }
	}
}







