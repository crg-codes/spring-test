package com.test.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class EmployeeSpecification {
	//Predicate represents a filter condition  where department ="IT"
	public static Specification<Employee> filterEmployees(
			String department,
			Double minSalary,
			String city
			)
	{   //root - Employee entity, query - db query, cb - CriteriaBuilder(Condition)
		return (root,query,cb)->{
			List<Predicate> predicates=
					new ArrayList<Predicate>();
			
			if(department!=null && !department.isBlank())
			{
				predicates.add(cb.equal(root.get("department"), department));
			}
			
			if(minSalary!=null)
			{
				predicates.add(cb.equal(root.get("salary"), minSalary));
			}
			
			if(city!=null && !city.isBlank())
			{
				predicates.add(cb.equal(root.get("city"), city));

			}
			//depertmet="IT" and salary=40000 and city="Chennai"
			return cb.and(predicates.toArray(new Predicate[0])
					);
			
		};
	}

}
