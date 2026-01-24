package model;

public abstract class BaseEntity {
    protected int id;
    protected String name;

    public BaseEntity(int id, String name) {
        setName(name);
        this.id = id;
    }

    public abstract String getEntityType();
    public abstract boolean isValid();

    public void printInfo() {
        System.out.println(getEntityType() + ": " + name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }
}
