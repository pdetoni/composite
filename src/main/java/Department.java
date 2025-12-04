import java.util.ArrayList;
import java.util.List;

public class Department extends OrganizationalUnit {

    private List<OrganizationalUnit> units;

    public Department(String description) {
        super(description);
        this.units = new ArrayList<>();
    }

    public void addUnit(OrganizationalUnit unit) {
        this.units.add(unit);
    }

    @Override
    public String getStructure() {
        String output = "";
        output = "Department: " + this.getDescription() + "\n";
        for (OrganizationalUnit unit : units) {
            output += unit.getStructure();
        }
        return output;
    }
}
