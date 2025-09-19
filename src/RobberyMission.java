public class RobberyMission implements MissionEventListener{

    int money;
    GangMember[] gangMembers = new GangMember[3];
    MissionEventListener mission;

    public RobberyMission(MissionEventListener mission) {
        this.mission = mission;
    }

    @Override
    public void onMissionSuccess(int totalSuccessRate, int missionOutcome) {

    }

    @Override
    public void onMissionFailed(int totalSuccessRate, int missionOutcome) {

    }
}
