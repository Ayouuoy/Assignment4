package model;

public class Planet extends BaseEntity {

    private int hazardLevel;

    public Planet(int id, String name, int hazardLevel) {
        super(id, name);
        this.hazardLevel = hazardLevel;
    }

    @Override
    public String getEntityType() {
        return "Planet";
    }

    @Override
    public boolean isValid() {
        return hazardLevel >= 0 && hazardLevel <= 10;
    }

    public int getHazardLevel() {
        return hazardLevel;
    }
}
