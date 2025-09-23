public class GangMember {
    int percentIn ;
    public GangMember(ExperienceLevel experienceLevel) {
        switch (experienceLevel) {
            case NOVICE:
                this.percentIn = 5;
                break;
            case INTERMEDIATE:
                this.percentIn = 15;
                break;
            case EXPERT:
                this.percentIn = 25;
                break;
            case MASTER:
                this.percentIn = 40;
                break;
            default: System.out.println("Invalid ExperienceLevel");
                break;
        }
    }
}
