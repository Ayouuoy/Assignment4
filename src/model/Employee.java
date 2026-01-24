public class Employee  extends BaseEntity {
    private String role;
    private boolean alive;

    public Employee(int id, String name, String role, boolean alive) {
        super(id, name);
        this.role = role;
        this.alive = alive;
    }

    @Override
    public String getEntityType() {
        return "EMPLOYEE";
    }
    @Override
    public  boolean isActive() {
        return alive;
    }
}