import java.net.http.WebSocket;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MissionEventListener listener = new MissionEventListener() {
            @Override
            public void onMissionSuccess(int totalSuccessRate, int missionOutcome) {
                System.out.println("Robbery Mission Success!");
                System.out.println("the success chance was " + totalSuccessRate + "and the result was " + missionOutcome);
            }

            @Override
            public void onMissionFailed(int totalSuccessRate, int missionOutcome) {
                System.out.println("Robbery Mission failed!");
                System.out.println("the success chance was " + totalSuccessRate + "and the result was " + missionOutcome);
            }
        };
        RobberyMission robberyMission = new RobberyMission(listener);
        robberyMission.start();
    }
}
