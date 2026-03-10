
package com.project.auth;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SalarySlip 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Integer id;
	String email;
	String month;
    String profile;
    Integer basic;
    Integer hra;
    Integer allowance;
    Integer bonus;
    Integer pf;
    Integer tax;
    Integer grossSalary;
    Integer netSalary;
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public Integer getBasic() {
		return basic;
	}
	public void setBasic(Integer basic) {
		this.basic = basic;
	}
	public Integer getHra() {
		return hra;
	}
	public void setHra(Integer hra) {
		this.hra = hra;
	}
	public Integer getAllowance() {
		return allowance;
	}
	public void setAllowance(Integer allowance) {
		this.allowance = allowance;
	}
	public Integer getBonus() {
		return bonus;
	}
	public void setBonus(Integer bonus) {
		this.bonus = bonus;
	}
	public Integer getPf() {
		return pf;
	}
	public void setPf(Integer pf) {
		this.pf = pf;
	}
	public Integer getTax() {
		return tax;
	}
	public void setTax(Integer tax) {
		this.tax = tax;
	}
	public Integer getGrossSalary() {
		return grossSalary;
	}
	public void setGrossSalary(Integer grossSalary) {
		this.grossSalary = grossSalary;
	}
	public Integer getNetSalary() {
		return netSalary;
	}
	public void setNetSalary(Integer netSalary) {
		this.netSalary = netSalary;
	}
	public SalarySlip(Integer id, String email, String month, String profile, Integer basic, Integer hra,
			Integer allowance, Integer bonus, Integer pf, Integer tax, Integer grossSalary, Integer netSalary) {
		super();
		this.id = id;
		this.email = email;
		this.month = month;
		this.profile = profile;
		this.basic = basic;
		this.hra = hra;
		this.allowance = allowance;
		this.bonus = bonus;
		this.pf = pf;
		this.tax = tax;
		this.grossSalary = grossSalary;
		this.netSalary = netSalary;
	}
	public SalarySlip() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "SalarySlip [id=" + id + ", email=" + email + ", month=" + month + ", profile=" + profile + ", basic="
				+ basic + ", hra=" + hra + ", allowance=" + allowance + ", bonus=" + bonus + ", pf=" + pf + ", tax="
				+ tax + ", grossSalary=" + grossSalary + ", netSalary=" + netSalary + "]";
	}
    
    
	
    
    

}
