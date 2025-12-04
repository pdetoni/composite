public class Employee extends OrganizationalUnit {

    private String role;

    public Employee(String description, String role) {
        super(description);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String getStructure() {
        return "Employee: " + this.getDescription() + " - role: " + this.role + "\n";
    }
}
