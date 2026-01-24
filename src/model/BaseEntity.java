public abstract class BaseEntity {
    protected int id;
    protected String name;

    public BaseEntity(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract String getEntityType();
    public abstract boolean isActive();

    public String displayInfo() {
        return getEntityType() + ":" + name;
    }
}