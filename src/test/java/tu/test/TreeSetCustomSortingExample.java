package tu.test;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

import tu.assign.pojo.EmployeeComp;

public class TreeSetCustomSortingExample 
{

	public static void main(String[] args) 
	{
        // Custom comparator: sort by firstname alphabetically
        Comparator<EmployeeComp> firstNameComparator =
                Comparator.comparing(EmployeeComp::getFirstname);
        
        Comparator<EmployeeComp> lastNameComparator =
        		Comparator.comparing(EmployeeComp::getLastname);

        Set<EmployeeComp> employeesFname = new TreeSet<>(firstNameComparator);

        employeesFname.add(new EmployeeComp(3, "John", "Doe"));
        employeesFname.add(new EmployeeComp(1, "Amit", "Kumar"));
        employeesFname.add(new EmployeeComp(2, "Ravi", "Patel"));
        employeesFname.add(new EmployeeComp(4, "Amit", "Verma")); // same firstname

        System.out.println("EmployeeComp (custom sorting by firstname):");
        employeesFname.forEach(System.out::println);

//        Sorting By Last Name
        
//        Set<EmployeeComp> employeesLname = new TreeSet<>(lastNameComparator);
//
//        employeesLname.add(new EmployeeComp(3, "John", "Doe"));
//        employeesLname.add(new EmployeeComp(1, "Amit", "Kumar"));
//        employeesLname.add(new EmployeeComp(2, "Ravi", "Patel"));
//        employeesLname.add(new EmployeeComp(4, "Rohit", "Kumar")); // same lastname
//
//        System.out.println("EmployeeComp (custom sorting by lastname):");
//        employeesLname.forEach(System.out::println);

	}
}
