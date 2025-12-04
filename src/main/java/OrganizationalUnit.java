public abstract class OrganizationalUnit {

    private String description;

    public OrganizationalUnit(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public abstract String getStructure();
}
