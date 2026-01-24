public class ScrapItem extends BaseEntity implements Valuable, Risky {

    private int value;
    private int riskLevel;

    public ScrapItem(int id, String name, int value, int riskLevel) {
        super(id, name);
        this.value = value;
        this.riskLevel = riskLevel;
    }

    @Override
    public int getValue() {
        return value;
    }

    @Override
    public int getRiskLevel() {
        return riskLevel;
    }

    @Override
    public String getEntityType() {
        return "SCRAP";
    }

    @Override
    public boolean isActive() {
        return true;
    }
}