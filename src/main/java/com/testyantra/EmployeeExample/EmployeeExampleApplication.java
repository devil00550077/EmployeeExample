package com.testyantra.EmployeeExample;

import com.testyantra.EmployeeExample.entity.Employee;
import com.testyantra.EmployeeExample.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
@RequiredArgsConstructor
public class EmployeeExampleApplication implements CommandLineRunner {

	private final EmployeeRepo employeeRepo;

	public static void main(String[] args) {
		SpringApplication.run(EmployeeExampleApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		List<Employee> employees = List.of(

				new Employee(null, "Rahul Sharma", 9876543210L, "Thane, Maharashtra",
						"Male", "rahul@gmail.com", 25, 45000.0, "IT",
						LocalDate.of(2022, 5, 10), 3, LocalDateTime.now()),

				new Employee(null, "Priya Patil", 9876543211L, "Mumbai, Maharashtra",
						"Female", "priya@gmail.com", 27, 55000.0, "HR",
						LocalDate.of(2020, 8, 15), 5, LocalDateTime.now()),

				new Employee(null, "Amit Deshmukh", 9876543212L, "Pune, Maharashtra",
						"Male", "amit@gmail.com", 29, 65000.0, "Finance",
						LocalDate.of(2019, 3, 20), 6, LocalDateTime.now()),

				new Employee(null, "Sneha Kulkarni", 9876543213L, "Nashik, Maharashtra",
						"Female", "sneha@gmail.com", 24, 35000.0, "Marketing",
						LocalDate.of(2023, 1, 5), 2, LocalDateTime.now()),

				new Employee(null, "Rohan Joshi", 9876543214L, "Nagpur, Maharashtra",
						"Male", "rohan@gmail.com", 30, 75000.0, "IT",
						LocalDate.of(2018, 6, 12), 7, LocalDateTime.now()),

				new Employee(null, "Neha Shinde", 9876543215L, "Thane, Maharashtra",
						"Female", "neha@gmail.com", 26, 48000.0, "Sales",
						LocalDate.of(2021, 4, 18), 4, LocalDateTime.now()),

				new Employee(null, "Karan Mehta", 9876543216L, "Bangalore, Karnataka",
						"Male", "karan@gmail.com", 28, 80000.0, "Development",
						LocalDate.of(2019, 9, 25), 6, LocalDateTime.now()),

				new Employee(null, "Pooja More", 9876543217L, "Mumbai, Maharashtra",
						"Female", "pooja@gmail.com", 23, 32000.0, "Support",
						LocalDate.of(2023, 7, 10), 2, LocalDateTime.now()),

				new Employee(null, "Vikram Singh", 9876543218L, "Delhi",
						"Male", "vikram@gmail.com", 32, 95000.0, "Management",
						LocalDate.of(2016, 2, 14), 9, LocalDateTime.now()),

				new Employee(null, "Anjali Gupta", 9876543219L, "Hyderabad, Telangana",
						"Female", "anjali@gmail.com", 27, 60000.0, "Testing",
						LocalDate.of(2020, 11, 8), 5, LocalDateTime.now())
		);

		for (Employee employee : employees) {
			employeeRepo.save(employee);
		}
	}
}
