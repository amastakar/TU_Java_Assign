package tu.test;

import java.util.Set;
import java.util.TreeSet;

import tu.assign.pojo.EmployeeComp;

public class TreeSetDefaultSortingExample 
{

	public static void main(String[] args) 
	{
        Set<EmployeeComp> employees = new TreeSet<>();
        
        System.out.println("TreeSetDefaultSortingExample => EmployeeComp Adding below: \n"
        		+ "3 - John Doe ; 1 - Amit Kumar ; 2 - Ravi Patel ; 1 - Amit Kumar");

        employees.add(new EmployeeComp(3, "John", "Doe"));
        employees.add(new EmployeeComp(1, "Amit", "Kumar"));
        employees.add(new EmployeeComp(2, "Ravi", "Patel"));
        employees.add(new EmployeeComp(1, "Amit", "Kumar")); // duplicate id

        System.out.println("TreeSetDefaultSortingExample => EmployeeComp (default sorting by id):");
        employees.forEach(System.out::println);
    }
}
