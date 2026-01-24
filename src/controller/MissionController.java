package controller;

import service.MissionService;

public class MissionController {

    private MissionService service = new MissionService();

    public void createMission(String name, int planetId) {
        service.createMission(name, planetId);
        System.out.println("Mission created");
    }

    public void deleteMission(int id) {
        service.deleteMission(id);
        System.out.println("Mission deleted");
    }
}
