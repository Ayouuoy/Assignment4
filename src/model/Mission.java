package model;

import java.util.ArrayList;
import java.util.List;

public class Mission extends BaseEntity {

    private Planet planet;
    private List<SalvageItem> items = new ArrayList<>();
    private boolean active;

    public Mission(int id, String name, Planet planet) {
        super(id, name);
        this.planet = planet;
        this.active = true;
    }

    public void addItem(SalvageItem item) {
        items.add(item);
    }

    public double getTotalValue() {
        return items.stream().mapToDouble(SalvageItem::getValue).sum();
    }

    @Override
    public String getEntityType() {
        return "Mission";
    }

    @Override
    public boolean isValid() {
        return planet != null;
    }
}
