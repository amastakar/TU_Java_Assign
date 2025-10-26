package tu.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

import tu.assign.pojo.EmployeeComp;

public class EmployeeCompTreeSetTest {

    @Test
    public void testDefaultSortingById() {
        Set<EmployeeComp> empCompTre = new TreeSet<>();
        empCompTre.add(new EmployeeComp(3, "John", "Doe"));
        empCompTre.add(new EmployeeComp(1, "Amit", "Kumar"));
        empCompTre.add(new EmployeeComp(2, "Ravi", "Patel"));

        int firstId = empCompTre.iterator().next().getId();
        assertEquals(1, firstId, "Default sorting should be by ID ascending");
    }

    @Test
    public void testCustomSortingByFirstName() {
        Comparator<EmployeeComp> byFirstName = Comparator.comparing(EmployeeComp::getFirstname);
        Set<EmployeeComp> empCompTre = new TreeSet<>(byFirstName);
        empCompTre.add(new EmployeeComp(3, "John", "Doe"));
        empCompTre.add(new EmployeeComp(1, "Amit", "Kumar"));
        empCompTre.add(new EmployeeComp(2, "Ravi", "Patel"));

        String firstFirstname = empCompTre.iterator().next().getFirstname();
        assertEquals("Amit", firstFirstname, "Custom sorting should be by firstname alphabetically");
    }
}
