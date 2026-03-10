package com.project.auth;

import org.springframework.ai.chat.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SalaryAiService 
{
	private final ChatClient chatClient; //ChatClient is already created by Spring AI
	
	public SalaryAiService(ChatClient chatClient ) 
	{
		this.chatClient = chatClient;// this refers to current class object
	}
	
	public String anyalzeSalary(SalarySlip salary)
	{
		String prompt = """
				Analyze the salary structure and give:
					1. Tax saving suggestions
					2. Whether PF contribution is good
					3. Savings improvement tips
					4. Short financial health score (out of 10)
					
					Details:
					Role: %s
					Gross Salary: %d
					PF: %d
					Tax: %d

				Give simple advice.
				""".formatted(
				    salary.getProfile(),
				    salary.getGrossSalary(),
				    salary.getPf(),
				    salary.getTax()
				);
		
		 return chatClient.call(prompt);//send request
	}
}
