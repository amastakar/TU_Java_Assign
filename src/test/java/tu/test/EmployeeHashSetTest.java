package tu.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import tu.assign.pojo.Employee;

public class EmployeeHashSetTest {

    @Test
    public void testWithoutHashCodeOrEquals() {
        class Employee1 extends Employee {
            public Employee1(int id, String f, String l) { super(id, f, l); }
        }

        Set<Employee1> employees = new HashSet<>();
        Employee1 e1 = new Employee1(1, "John", "Doe");
        Employee1 e2 = new Employee1(1, "John", "Doe");

        employees.add(e1);
        employees.add(e2);

        System.out.println("Without equals/hashCode -> HashSet size: " + employees.size());
        assertEquals(2, employees.size(), "Both entries are treated as different objects");
    }

    @Test
    public void testWithOnlyHashCode() {
        class Employee2 extends Employee {
            public Employee2(int id, String f, String l) { super(id, f, l); }

            @Override
            public int hashCode() {
                return getId(); // simplistic hashcode
            }
        }

        Set<Employee2> employees = new HashSet<>();
        Employee2 e1 = new Employee2(1, "John", "Doe");
        Employee2 e2 = new Employee2(1, "John", "Doe");

        employees.add(e1);
        employees.add(e2);

        System.out.println("Only hashCode -> HashSet size: " + employees.size());
        assertEquals(2, employees.size(), "Without equals, duplicates still allowed");
    }

    @Test
    public void testWithOnlyEquals() {
        class Employee3 extends Employee {
            public Employee3(int id, String f, String l) { super(id, f, l); }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Employee3)) return false;
                Employee3 other = (Employee3) o;
                return getId() == other.getId()
                        && getFirstname().equals(other.getFirstname())
                        && getLastname().equals(other.getLastname());
            }
        }

        Set<Employee3> employees = new HashSet<>();
        Employee3 e1 = new Employee3(1, "John", "Doe");
        Employee3 e2 = new Employee3(1, "John", "Doe");

        employees.add(e1);
        employees.add(e2);

        System.out.println("Only equals -> HashSet size: " + employees.size());
        assertEquals(2, employees.size(), "HashSet uses hashCode first, so equals alone is insufficient");
    }

    @Test
    public void testWithHashCodeAndEquals() {
        class Employee4 extends Employee {
            public Employee4(int id, String f, String l) { super(id, f, l); }

            @Override
            public int hashCode() {
                return java.util.Objects.hash(getId(), getFirstname(), getLastname());
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Employee4)) return false;
                Employee4 other = (Employee4) o;
                return getId() == other.getId()
                        && getFirstname().equals(other.getFirstname())
                        && getLastname().equals(other.getLastname());
            }
        }

        Set<Employee4> employees = new HashSet<>();
        Employee4 e1 = new Employee4(1, "John", "Doe");
        Employee4 e2 = new Employee4(1, "John", "Doe");

        employees.add(e1);
        employees.add(e2);

        System.out.println("Both hashCode & equals -> HashSet size: " + employees.size());
        assertEquals(1, employees.size(), "Duplicates are prevented when both methods are correct");
    }
}

