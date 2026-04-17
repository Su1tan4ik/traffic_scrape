package lab1;
import java.util.*;

public class NetflixSubscriptionTest {
    public static void main(String[] args){
        System.out.print("Enter your name : ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("Enter your plan : 1 - basic, 2 - stadard, 3 - premium");
        int plansubs = sc.nextInt();
        NetflixSubscription.Plan selectedPlan;
        switch (plansubs) {
            case 1:
                selectedPlan = NetflixSubscription.Plan.Basic;
                break;
            case 2:
                selectedPlan = NetflixSubscription.Plan.Standard;
                break;
            case 3:
                selectedPlan = NetflixSubscription.Plan.Premium;
                break;
            default:
                System.out.println("Неверный выбор. Установлен план по умолчанию: BASIC.");
                selectedPlan = NetflixSubscription.Plan.Basic;
        }
        int plan = sc.nextInt();
        NetflixSubscription subscriber1 = new NetflixSubscription(name,selectedPlan);
        NetflixSubscription subscriber2 = new NetflixSubscription("Sultan");
        subscriber1.printDetails();
        subscriber2.printDetails();

        subscriber2.upgradePlan(NetflixSubscription.Plan.Standard);
        subscriber2.printDetails();

        NetflixSubscription.totalSubscribers();
    }
}


