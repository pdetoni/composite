import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompanyTest {

    @Test
    void shouldReturnCompanyStructure() {

        Department department1 = new Department("Human Resources");

        Department department2 = new Department("Technology");
        Employee employee21 = new Employee("John Smith", "Software Engineer");
        department2.addUnit(employee21);

        Department department3 = new Department("Operations");
        Employee employee31 = new Employee("Emily Clark", "Operations Manager");
        Employee employee32 = new Employee("David Johnson", "Logistics Coordinator");
        department3.addUnit(employee31);
        department3.addUnit(employee32);

        Department structure = new Department("Full Organization");
        structure.addUnit(department1);
        structure.addUnit(department2);
        structure.addUnit(department3);

        Company company = new Company();
        company.setStructure(structure);

        assertEquals("Department: Full Organization\n" +
                        "Department: Human Resources\n" +
                        "Department: Technology\n" +
                        "Employee: John Smith - role: Software Engineer\n" +
                        "Department: Operations\n" +
                        "Employee: Emily Clark - role: Operations Manager\n" +
                        "Employee: David Johnson - role: Logistics Coordinator\n",
                company.getStructure());
    }

    @Test
    void shouldThrowExceptionWhenCompanyHasNoStructure() {
        try {
            Company company = new Company();
            company.getStructure();
            fail();
        } catch (NullPointerException e) {
            assertEquals("Company without structure", e.getMessage());
        }
    }
}
