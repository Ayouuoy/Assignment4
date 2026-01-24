import controller.MissionController;
import model.*;

public class Main {
    public static void main(String[] args) {

        SalvageItem item1 = new Artifact(1, "Damir", 1500, 8);
        SalvageItem item2 = new Scrap(2, "Alizhan", 300, 3);

        item1.printInfo();
        item2.printInfo();

        MissionController controller = new MissionController();
        controller.createMission("Moon Run", 1);
    }
}
