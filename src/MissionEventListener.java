public interface MissionEventListener {
    void onMissionSuccess(int totalSuccessRate, int
            missionOutcome);
    void onMissionFailed(int totalSuccessRate, int
            missionOutcome);

}
