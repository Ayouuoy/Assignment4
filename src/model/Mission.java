public class Mission extends BaseEntity {
    private String status;

    private List<Employee> crew;
    private List<ScrapItem> scrapItems;

    public Mission(int id, String name, String status, List<Employee> crew, List<ScrapItem> scrapItems) {
        super(id, name);
        this.status = status;
        this.crew = crew;
        this.scrapItems = scrapItems;
    }

    @Override
    public String getEntityType() {
        return "MISSION";
    }
    @Override
    public boolean isActive() {
        return "ACTIVE".equals(status);
    }
}