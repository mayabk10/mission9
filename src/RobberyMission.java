import java.util.Random;
import java.util.Scanner;

public class RobberyMission implements MissionEventListener{

    int money;
    GangMember[] gangMembers = new GangMember[3];
    MissionEventListener mission;

    public RobberyMission(MissionEventListener mission) {

        this.mission = mission;
    }

    public void onMissionSuccess(int totalSuccessRate, int missionOutcome) {

    }

    public void onMissionFailed(int totalSuccessRate, int missionOutcome) {

    }
    public void start(){
       int budget = generateRandomBudget(1000,500);
        int reduction = 0;
       for(int i=0;i<3;i++) {
            reduction=0;
           if (budget < 100) {
               i++;
               System.out.println("u broke,loser");
           } else {
               System.out.println("your budget is " + budget);
               System.out.println("who would you like to hire?");
               System.out.println("1. a NOVICE gang member in 100 price and 5 percent increase int success rate ?");
               System.out.println("2. a INTERMEDIATE gang member in 200 price and 15 percent increase int success rate ?");
               System.out.println("3. a EXPERT gang member in 300 price and 25 percent increase int success rate ?");
               System.out.println("4. a MASTER gang member in 400 price and 40 percent increase int success rate ?");
               System.out.println("please type in a number ");
               Scanner scanner = new Scanner(System.in);

               int userInput = scanner.nextInt();
               while (userInput < 1 || userInput > 4) {
                   System.out.println("please type in a number ");
                   userInput = scanner.nextInt();
               }
               switch (userInput) {
                   case 1:
                       reduction = 100;
                       break;
                   case 2:
                       reduction = 200;
                       break;
                   case 3:
                       reduction = 300;
                       break;
                   case 4:
                       reduction = 400;
                       break;
                   default:
               }
               while (reduction >budget) {
                   System.out.println("please type in a number ");
                   userInput = scanner.nextInt();
                   switch (userInput) {
                       case 1:
                           reduction = 100;
                           break;
                       case 2:
                           reduction = 200;
                           break;
                       case 3:
                           reduction = 300;
                           break;
                       case 4:
                           reduction = 400;
                           break;
                       default:
                           break;
                   }
               }
               this.gangMembers[i] = new GangMember(ExperienceLevel.values()[userInput - 1]);
               budget = budget - reduction;


           }
       }
        int successRate = 0;
        for(int j=0;j<3;j++){
            if(this.gangMembers[j]!=null)
            successRate += this.gangMembers[j].percentIn;
        }
        Random rand = new Random();
        int success = rand.nextInt(100);
        if(success<=successRate){
        this.mission.onMissionSuccess(successRate,success);
        }
        else {
        this.mission.onMissionFailed(successRate,success);
        }
    }
    private int generateRandomBudget(int maxBudget,int minBudget){
        Random rand = new Random();
        int random = rand.nextInt(maxBudget-minBudget+1);
        return random;
    }
    private int generateRandomBudget(int maxBudget){
       Random rand = new Random();
        int random = rand.nextInt(maxBudget+1);
        return random;
    }
}
