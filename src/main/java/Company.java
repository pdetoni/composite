public class Company {

    private OrganizationalUnit structure;

    public void setStructure(OrganizationalUnit structure) {
        this.structure = structure;
    }

    public String getStructure() {
        if (this.structure == null) {
            throw new NullPointerException("Company without structure");
        }
        return this.structure.getStructure();
    }
}
